package org.xue.xue_iot.Mapper;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;
import org.xue.xue_iot.pojo.Category;

import java.util.List;

@Mapper
public interface CategoryMapper {
    @Select("SELECT c.name FROM category c " +
            "join article_category ac ON c.id = ac.category_id " +
            "WHERE ac.article_id = #{id}")
    List<String> getAllCategoriesById(Long id);
    @Select("SELECT * FROM category WHERE name = #{name}")
    Category findByName(String name);
    @Insert("INSERT INTO category (name) VALUES (#{name})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insertCategory(Category category);
}
