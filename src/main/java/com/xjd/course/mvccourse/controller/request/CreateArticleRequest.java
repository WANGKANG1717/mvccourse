package com.xjd.course.mvccourse.controller.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "创建新的稿件")
public class CreateArticleRequest {
    @Schema(description = "新稿件的标题")
    private String title;

    @Schema(description = "新稿件的正文")
    private String content;
}
