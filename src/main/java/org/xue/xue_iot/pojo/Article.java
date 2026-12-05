package org.xue.xue_iot.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
@AllArgsConstructor
@NoArgsConstructor
@Data
//需同时返回：文章信息、作者信息、分类信息、标签列表、该文章下的所有评论
public class Article {
    private Long id;
    private String title;
    private String content;
    private String coverUrl;
    private String author;
    private List<String> tags;
    private List<Comment> comments;
    private List<String> categories;
    private LocalDateTime createTime;
}
