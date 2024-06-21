package com.xjd.course.mvc.controller.reponse;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "查询文章详情返回参数")
public class ArticleDetailResponse {

    @Schema(description = "文章id")
    private int id;

    @Schema(description = "文章标题")
    private String title;

    @Schema(description = "文章正文内容")
    private String content;

    @Schema(description = "文章的封面")
    private String image;

    @Schema(description = "文章的作者id")
    private int author_id;

    @Schema(description = "文章的作者用户名")
    private String author_name;

    @Schema(description = "文章的作者的头像")
    private String author_avatar;

    @Schema(description = "创建时间")
    private LocalDateTime createdTime;

    @Schema(description = "更新时间")
    private LocalDateTime updatedTime;

}
