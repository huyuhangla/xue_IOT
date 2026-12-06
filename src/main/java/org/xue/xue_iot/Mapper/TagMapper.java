package org.xue.xue_iot.Mapper;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;
import org.xue.xue_iot.pojo.Tag;

import java.util.List;

@Mapper
public interface TagMapper {
    @Select("select * from tag where name = #{name}")
    public Tag findByName(String name);

    @Insert("insert into tag(name) values(#{name})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    public void insert(Tag tag);

    @Select("select tag.id, tag.name, count(article_tag.tag_id) " +
            "as `count` from tag left join article_tag on tag.id = article_tag.tag_id " +
            "group by tag.id,tag.name order by tag.id")
    public List<Tag> getAllTags();

    @Select("select t.name from tag t " +
            "join article_tag at on at.tag_id = t.id where at.article_id = #{articleId}")
    public List<String> findByArticleId(Long article_id);
}
