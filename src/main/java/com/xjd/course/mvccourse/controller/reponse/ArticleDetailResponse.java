package com.xjd.course.mvccourse.controller.reponse;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "查询返回稿件的详细信息")
public class ArticleDetailResponse {
    @Schema(description = "这是数据的id")
    private Long id;

    @Schema(description = "文章的标题")
    private String title;

    @Schema(description = "正文内容")
    private String content;

    @Schema(description = "创建时间")
    private LocalDateTime createdTime;

    @Schema(description = "更新时间")
    private LocalDateTime  updatedTime;
}
