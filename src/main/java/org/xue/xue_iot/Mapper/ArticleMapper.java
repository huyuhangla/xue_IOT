package org.xue.xue_iot.Mapper;

import org.apache.ibatis.annotations.*;
import org.xue.xue_iot.pojo.Article;
import org.xue.xue_iot.pojo.ArticleRequest;

import java.util.List;
import java.util.Map;

@Mapper
public interface ArticleMapper {
    @Insert("insert into article(title, content, cover_url, author) values(#{title}, #{content}, #{coverUrl}, #{author})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    public void insert(Article article);
    @Select("select * from article where id = #{id}")
    public Article findById(Long id);
    @Update("update article set title = #{request.title}, content = #{request.content}, cover_url = #{request.coverUrl} where id = #{id}")
    public void update(@Param("request") ArticleRequest request, @Param("id") Long id);
    @Update("update article set comment_count = comment_count + 1 where id = #{articleId}")
    public void upDateCommentCount(@Param("articleId") Long articleId);
    Long countArticle(@Param("category") String category,@Param("tag") String tag);
    public List<Map<String,Object>> findArticleByPage(@Param("offset") int offset,
                                                @Param("size") int size,
                                                @Param("page") int page,
                                                @Param("category") String category,
                                                @Param("tag") String tag,
                                                      @Param("sort") String sort
                                                );
    @Select("select author from article where id = #{id}")
    public String selectAuthorById(@Param("id") Long id);
    @Delete("delete from article where id = #{id}")
    public void deleteById(@Param("id") Long id);
    @Update("update article set comment_count = comment_count - 1 where id = #{articleId}")
    public void decreaseCommencecount(@Param("articleId") Long articleId);
}
