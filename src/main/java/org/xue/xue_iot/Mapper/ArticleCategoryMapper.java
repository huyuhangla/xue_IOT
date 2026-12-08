package org.xue.xue_iot.Mapper;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
@Mapper
public interface ArticleCategoryMapper {
    @Insert("Insert into article_category (article_id, category_id) values (#{articleId}, #{categoryId}) ")
    public void insert(@Param("articleId") Long articleId, @Param("categoryId") Long categoryId);
    @Delete("delete from article_category where article_id = #{articleId}")
    public void deleteByArticleId(@Param("articleId") Long articleId);
    @Delete("delete from article_category where category_id = #{categoryId}")
    public void deleteByCategoryId(@Param("categoryId") Long categoryId);
}
