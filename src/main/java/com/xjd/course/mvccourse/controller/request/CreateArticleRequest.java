package com.xjd.course.mvccourse.controller.request;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "创建新的文章")
public class CreateArticleRequest {
    @Schema(description = "输入的文章id")
    private Long id;

    @Schema(description = "输入的文章标题")
    private String title;

    @Schema(description = "输入的文章正文内容")
    private String content;

    @Schema(description = "输入的文章封面图片")
    private String image;

    @Schema(description = "输入的文章标题关键字")
    private String tiltle_search;

    @Schema(description = "当前页数")
    private Integer page;

    @Schema(description = "每页显示的文章数")
    private Integer size;




}
