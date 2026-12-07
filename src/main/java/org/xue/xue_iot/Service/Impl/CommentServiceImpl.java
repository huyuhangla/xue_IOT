package org.xue.xue_iot.Service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.xue.xue_iot.Exception.BusinessException;
import org.xue.xue_iot.Mapper.ArticleMapper;
import org.xue.xue_iot.Mapper.CommentMapper;
import org.xue.xue_iot.Service.CommentService;
import org.xue.xue_iot.pojo.Comment;
import org.xue.xue_iot.pojo.ErrorCode;
import org.xue.xue_iot.pojo.Result;

import java.util.List;

@Service
public class CommentServiceImpl implements CommentService {

    @Autowired
    private CommentMapper commentMapper;
    @Autowired
    private ArticleMapper articleMapper;

    public List<Comment> findByArticleId(Long articleId) {

        return commentMapper.findByArticleId(articleId);
    }

    @Override
    @Transactional
    public Result createComment(String commentText, Long articleId, String username) {
        if (articleMapper.findById(articleId) == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND, "文章不存在");
        }
        if (commentText == null || commentText.trim().isEmpty()) {
            throw new BusinessException(ErrorCode.PARAM_INVALID, "评论内容不能为空");
        }
        Comment comment = new Comment();
        comment.setUsername(username);
        comment.setContent(commentText);
        comment.setArticleId(articleId);
        commentMapper.createComment(comment);
        articleMapper.upDateCommentCount(articleId);
        Long commentId = comment.getId();
        Comment saved = commentMapper.findById(commentId);
        return Result.success(saved);
    }
    @Override
    public Long findArticleIdByCommentId(Long commentId) {
        return commentMapper.findArticleIdByCommentId(commentId);
    }
    @Override
    @Transactional
    public Result deleteById(Long commentId) {
        Long articleId = commentMapper.findArticleIdByCommentId(commentId);
        if(articleId == null){
            throw new BusinessException(ErrorCode.NOT_FOUND, "文章不存在");
        }
        commentMapper.deleteById(commentId);
        articleMapper.decreaseCommencecount(articleId);
        return Result.success("删除操作成功");
    }
}