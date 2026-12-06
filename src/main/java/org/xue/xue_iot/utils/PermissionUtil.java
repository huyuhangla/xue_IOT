package org.xue.xue_iot.utils;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.xue.xue_iot.Exception.BusinessException;
import org.xue.xue_iot.Mapper.ArticleMapper;
import org.xue.xue_iot.pojo.ErrorCode;

import java.awt.*;
import java.util.Map;

@Component
public class PermissionUtil {
    private static ArticleMapper articleMapper;
    @Autowired
    public void setArticleMapper(ArticleMapper articleMapper) {
        PermissionUtil.articleMapper = articleMapper;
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
            claims = JWTutil.parseToken(token);
        } catch (Exception e) {
            throw new BusinessException(ErrorCode.UNAUTHORIZED, "Token 已过期或解析失败");
        }
        Object username = claims.get("username");
        if (username == null) {
            throw new BusinessException(ErrorCode.UNAUTHORIZED, "Token 中缺少 username");
        }
        return username.toString();
    }
    public static boolean isAuthor(Long articleId) {
        String currentUsername = getCurrentUsername();
        String author = articleMapper.selectAuthorById(articleId);
        if (author == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND, "文章不存在");
        }
        if (!author.equals(currentUsername)) {
            throw new BusinessException(ErrorCode.FORBIDDEN, "仅作者本人可执行此操作");
        }
        return true;
    }
}
