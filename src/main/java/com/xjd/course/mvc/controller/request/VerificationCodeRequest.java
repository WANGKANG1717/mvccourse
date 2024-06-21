package com.xjd.course.mvc.controller.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "管理页面的请求")
public class VerificationCodeRequest {
    @Schema(description = "输入的邮箱")
    private String e_email;

    @Schema(description = "输入的用户邮箱")
    private String u_email;
}
