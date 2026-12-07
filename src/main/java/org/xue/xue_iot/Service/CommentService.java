package org.xue.xue_iot.Service;

import org.xue.xue_iot.pojo.Comment;
import org.xue.xue_iot.pojo.Result;

import java.util.List;

public interface CommentService {
    public List<Comment> findByArticleId(Long articleId);
    public Result createComment(String comment,Long articleId,String username);
    public Long findArticleIdByCommentId(Long commentId);
    public Result deleteById(Long commentId);
}
