package com.xjd.course.mvc.controller.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "管理页面的请求")
public class UserUpdateRequest {

    @Schema(description = "输入的用户名")
    private String u_name;

    @Schema(description = "输入的用户密码")
    private String u_password;

    @Schema(description = "用户简介")
    private String u_about;

    @Schema(description = "用户头像")
    private String u_avatar;

}
