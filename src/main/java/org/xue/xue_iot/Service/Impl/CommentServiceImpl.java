package org.xue.xue_iot.Service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.xue.xue_iot.Mapper.CommentMapper;
import org.xue.xue_iot.Service.CommentService;
import org.xue.xue_iot.pojo.Comment;

import java.util.List;
@Service
public class CommentServiceImpl implements CommentService {

    @Autowired
    private CommentMapper commentMapper;
    public List<Comment> findByArticleId(Long articleId) {
        return commentMapper.findByArticleId(articleId) ;
    }
}
