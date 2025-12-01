package com.animesh.post.dto;

public class PostDto {
    private Long id;
    private String title;
    private String description;
    private String content;
    private Long userId;

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public PostDto() {
    }

    public PostDto(Long id, String title, String description, String content,Long userId) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.content = content;
        this.userId=userId;
    }
}
