package com.example.scenicshare.model;

import jakarta.validation.constraints.NotBlank;

public class CreatePostRequest {
    @NotBlank(message = "标题不能为空")
    private String title;

    @NotBlank(message = "介绍不能为空")
    private String description;

    @NotBlank(message = "图片地址不能为空")
    private String imageUrl;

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

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

}
