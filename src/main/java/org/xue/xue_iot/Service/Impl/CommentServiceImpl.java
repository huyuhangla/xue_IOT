package org.xue.xue_iot.Service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.xue.xue_iot.Mapper.ArticleMapper;
import org.xue.xue_iot.Mapper.CommentMapper;
import org.xue.xue_iot.Service.CommentService;
import org.xue.xue_iot.pojo.Comment;
import org.xue.xue_iot.pojo.Result;
import org.xue.xue_iot.utils.JWTutil;

import java.util.List;
@Service
public class CommentServiceImpl implements CommentService {

    @Autowired
    private CommentMapper commentMapper;
    @Autowired
    private ArticleMapper articleMapper;

    public List<Comment> findByArticleId(Long articleId) {

        return commentMapper.findByArticleId(articleId) ;
    }
    @Override
    @Transactional
    public Result createComment(String commentText,Long articleId,String username){
        if (articleMapper.findById(articleId) != null) {
            if (commentText != null && !commentText.trim().isEmpty()) {
                Comment comment = new Comment();
                comment.setUsername(username);
                comment.setContent(commentText);
                comment.setArticleId(articleId);
                commentMapper.createComment(comment);
                articleMapper.updatecommentcount(articleId);
                return Result.success(comment);
            }
            else{
                return Result.fail("评论内容不能为空");
            }
        }
        else{
            return Result.fail("文章不存在");
        }
    }
}
