package org.xue.xue_iot.pojo;

import java.time.LocalDateTime;

public class Comment {
    private Long id;
    private String username;
    private String content;
    private LocalDateTime createTime;
    private Long articleId;

    public Comment(){
    }

    public Comment(Long id, String username, String content, LocalDateTime createTime, Long articleId) {
        this.id = id;
        this.username = username;
        this.content = content;
        this.createTime = createTime;
        this.articleId = articleId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    public Long getArticleId() {
        return articleId;
    }

    public void setArticleId(Long articleId) {
        this.articleId = articleId;
    }
}
