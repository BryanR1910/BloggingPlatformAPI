package com.bryan.BloggingPlatformAPI.model;

import java.time.LocalDate;

public class Post {

    private int id;
    private String title;
    private String content;
    private String category;
    private String[] tags;
    private LocalDate createdAt;
    private LocalDate updatedAt;

    public Post() {
    }

    public Post(String title, String content, String category, String[] tags) {
        this.title = title;
        this.content = content;
        this.category = category;
        this.tags = tags;
        createdAt = LocalDate.now();
        updatedAt = null;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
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

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String[] getTags() {
        return tags;
    }

    public void setTags(String[] tags) {
        this.tags = tags;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDate getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDate updatedAt) {
        this.updatedAt = updatedAt;
    }
}
