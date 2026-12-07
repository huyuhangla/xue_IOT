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
    @Select("select a.id from Comment c left join Article a on c.article_id = a.id where c.id = #{commentId}")
    public Long findArticleIdByCommentId(Long commentId);
    @Select("select username from Comment where id = #{commentId}")
    public String selectOwnerById(Long commentId);
    @Delete("delete from Comment where id = #{id}")
    public void deleteById(Long id);
}
