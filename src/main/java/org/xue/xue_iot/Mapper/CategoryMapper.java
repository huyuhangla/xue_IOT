package org.xue.xue_iot.Mapper;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;
import org.xue.xue_iot.pojo.Category;

import java.util.List;
import java.util.Map;

@Mapper
public interface CategoryMapper {
    @Select("SELECT c.name FROM category c " +
            "join article_category ac ON c.id = ac.category_id " +
            "WHERE ac.article_id = #{id}")
    public List<String> getAllCategoriesById(Long id);
    @Select("SELECT * FROM category WHERE name = #{name}")
    public Category findByName(String name);
    @Insert("INSERT INTO category (name,creator) VALUES (#{name},#{creator})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    public void insertCategory(Category category);
    @Select("select c.id,c.name,c.create_time,c.creator,count(ac.article_id) as articleCount" +
            " from category c left join article_category ac ON c.id = ac.category_id " +
            "group by c.id,c.name,c.create_time,c.creator")
    public List<Map<String,Object>> getAllCategories();
    @Select("select creator from category where id = #{id}")
    public String selectOwnerById(Long id);
    @Select("select count(ac.article_id) as count from article_category ac where ac.category_id = #{id} ")
    public int getCount(Long id);
}
