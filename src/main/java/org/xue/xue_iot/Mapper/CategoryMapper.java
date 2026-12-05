package org.xue.xue_iot.Mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface CategoryMapper {
    @Select("SELECT c.name FROM category c " +
            "join article_category ac ON c.id = ac.category_id " +
            "WHERE ac.article_id = #{id}")
    List<String> getAllCategoriesById(Long id);
}
