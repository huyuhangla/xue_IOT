package org.xue.xue_iot.Mapper;

import org.apache.ibatis.annotations.*;
import org.xue.xue_iot.pojo.Comment;

import java.util.List;

@Mapper
public interface CommentMapper {
    @Select("select * from Comment where article_id = #{articleId} order by create_time ")
    public List<Comment> findByArticleId(Long articleId);
    @Insert("insert into Comment (username, content, article_id) values (#{comment.username}, #{comment.content}, #{comment.articleId})")
    @Options(useGeneratedKeys = true, keyProperty = "comment.id")
    public void createComment(@Param("comment") Comment comment);
    @Select("select * from Comment where id = #{id}")
    public Comment findById(Long id);
}
