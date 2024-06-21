package com.xjd.course.mvc.controller.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "管理页面的请求")
public class FindPasswordRequest {
    @Schema(description = "输入的新密码")
    private String u_password;

    @Schema(description = "输入的验证码")
    private String e_verifcode;

    @Schema(description = "输入的邮箱")
    private String u_email;
}
