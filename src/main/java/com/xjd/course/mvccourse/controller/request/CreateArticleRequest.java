package com.xjd.course.mvccourse.controller.request;


import io.swagger.v3.oas.annotations.media.Schema;

public class CreateArticleRequest {


    @Schema(description = "稿件的标题")
    private String title;

    @Schema(description = "稿件的内容")
    private String content;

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
}
