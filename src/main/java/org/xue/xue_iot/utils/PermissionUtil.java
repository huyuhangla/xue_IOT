package org.xue.xue_iot.utils;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.xue.xue_iot.Exception.BusinessException;
import org.xue.xue_iot.Mapper.ArticleMapper;
import org.xue.xue_iot.Mapper.CategoryMapper;
import org.xue.xue_iot.Mapper.CommentMapper;
import org.xue.xue_iot.pojo.ErrorCode;

import java.util.Map;

@Component
public class PermissionUtil {
    private static ArticleMapper articleMapper;
    private static CommentMapper commentMapper;
    private static CategoryMapper categoryMapper;
    @Autowired
    public void setCategoryMapper(CategoryMapper categoryMapper) {
        PermissionUtil.categoryMapper = categoryMapper;
    }
    @Autowired
    public void setArticleMapper(ArticleMapper articleMapper) {
        PermissionUtil.articleMapper = articleMapper;
    }
    @Autowired
    public void setCommentMapper(CommentMapper commentMapper) {
        PermissionUtil.commentMapper = commentMapper;
    }
    private static HttpServletRequest getRequest(){
        ServletRequestAttributes attrs = (ServletRequestAttributes) RequestContextHolder.currentRequestAttributes();
        return attrs.getRequest();
    }
    public static String getCurrentUsername() {
        String token = getRequest().getHeader("Authorization");
        if (token == null || token.trim().isEmpty()) {
            throw new BusinessException(ErrorCode.UNAUTHORIZED, "缺少 Authorization 请求头");
        }
        Map<String, Object> claims;
        try {
            claims = JWTutil.parseTokenFromHeader(token);
        } catch (Exception e) {
            throw new BusinessException(ErrorCode.UNAUTHORIZED, "Token 已过期或解析失败");
        }
        Object username = claims.get("username");
        if (username == null) {
            throw new BusinessException(ErrorCode.UNAUTHORIZED, "Token 中缺少 username");
        }
        return username.toString();
    }
    public static void isAuthor(Long articleId) {
        String currentUsername = getCurrentUsername();
        String author = articleMapper.selectAuthorById(articleId);
        if (author == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND, "文章不存在");
        }
        if (!author.equals(currentUsername)) {
            throw new BusinessException(ErrorCode.FORBIDDEN, "仅作者本人可执行此操作");
        }
    }
    /*public static void isCommentOwner(Long commentId) {
        String currentName = getCurrentUsername();
        String owner = commentMapper.selectOwnerById(commentId);
        if (owner == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND, "评论不存在");
        }
        if (!owner.equals(currentName)) {
            throw new BusinessException(ErrorCode.FORBIDDEN, "仅评论者本人可执行此操作");
        }
    }*/
    public static void isCategoryOwner(Long categoryId) {
        String currentName = getCurrentUsername();
        String owner = categoryMapper.selectOwnerById(categoryId);
        if (owner == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND, "分类不存在");
        }
        if (!owner.equals(currentName)) {
            throw new BusinessException(ErrorCode.FORBIDDEN, "仅创建者本人可执行此操作");
        }
    }
    public static void isAuthorOrCommentOwner(Long articleId, Long commentId) {
        String currentUsername = getCurrentUsername();
        String articleAuthor = articleMapper.selectAuthorById(articleId);
        String commentOwner = commentMapper.selectOwnerById(commentId);
        if (commentOwner == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND, "评论不存在");
        }
        if (currentUsername.equals(commentOwner) || currentUsername.equals(articleAuthor)) {
            return;
        }
        throw new BusinessException(ErrorCode.FORBIDDEN, "仅评论作者本人或文章作者可删除");
    }
}
