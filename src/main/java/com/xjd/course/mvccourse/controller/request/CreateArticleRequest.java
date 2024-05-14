package com.xjd.course.mvccourse.controller.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotBlank;

@Getter
@Setter
public class CreateArticleRequest {
    @Schema(description = "标题")
    @NotBlank
    private String title;

    @Schema(description = "内容")
    private String content;
}
