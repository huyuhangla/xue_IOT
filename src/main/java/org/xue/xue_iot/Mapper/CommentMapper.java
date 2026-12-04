package org.xue.xue_iot.Mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.xue.xue_iot.pojo.Comment;

import java.util.List;

@Mapper
public interface CommentMapper {
    @Select("select * from Comment where article_id = #{articleId}")
    public List<Comment> findByArticleId(Long articleId);
}
