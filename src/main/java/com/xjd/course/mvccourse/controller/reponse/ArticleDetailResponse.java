package com.xjd.course.mvccourse.controller.reponse;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "查询返回稿件的详细信息")
public class ArticleDetailResponse {
    @Schema(description = "文章ID")
    private Long id;
    @Schema(description = "文章标题")
    private String title;
    @Schema(description = "文章目录")
    private String content;
    @Schema(description = "创建时间")
    private LocalDateTime createdTime;
}
