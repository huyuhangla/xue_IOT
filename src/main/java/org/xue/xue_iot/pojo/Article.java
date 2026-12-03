package org.xue.xue_iot.pojo;

import java.time.LocalDateTime;
import java.util.List;

//需同时返回：文章信息、作者信息、分类信息、标签列表、该文章下的所有评论
public class Article {
    private Long id;
    private String title;
    private String content;
    private String coverUrl;
    private String author;
    private Long categoryId;
    private String categoryName;
    private List<String> tags;
    private List<Comment> comments;
    private LocalDateTime createTime;
    public Article() {

    }

    public Article(Long id, String title,
                   String content, String coverUrl,
                   String author, Long categoryId,
                   String categoryName,
                   List<String> tags,
                   List<Comment> comments,
                   LocalDateTime createTime) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.coverUrl = coverUrl;
        this.author = author;
        this.categoryId = categoryId;
        this.categoryName = categoryName;
        this.tags = tags;
        this.comments = comments;
        this.createTime = createTime;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public List<String> getTags() {
        return tags;
    }

    public void setTags(List<String> tags) {
        this.tags = tags;
    }

    public List<Comment> getComments() {
        return comments;
    }

    public void setComments(List<Comment> comments) {
        this.comments = comments;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getCoverUrl() {
        return coverUrl;
    }

    public void setCoverUrl(String coverUrl) {
        this.coverUrl = coverUrl;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }
}
