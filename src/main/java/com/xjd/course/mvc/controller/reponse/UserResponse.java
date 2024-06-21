package com.xjd.course.mvc.controller.reponse;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "管理页面的返回参数")
public class UserResponse {

        @Schema(description = "用户id")
        private int u_id;

        @Schema(description = "用户名")
        private String u_name;

//        @Schema(description = "用户密码")
//        private String u_password;

        @Schema(description = "用户邮箱")
        private String u_email;

        @Schema(description = "用户简介")
        private String u_about;

        @Schema(description = "用户头像")
        private String u_avatar;

        @Schema(description = "用户代币")
        private int u_coin;

        @Schema(description = "用户经验")
        private int u_exp;

        @Schema(description = "用户角色")
        private int r_id;

        @Schema(description = "角色名称")
        private String r_name;

//        @Schema(description = "用户角色数组")
//        private int[] r_id_array;
//
//        @Schema(description = "角色名称数组")
//        private String[] r_name_array;


//        @Schema(description = "角色权限")
//        private int p_id;
//
//        @Schema(description = "权限名称")
//        private String p_name;
//
//        @Schema(description = "创建时间")
//        private LocalDateTime u_createTime;

        @Schema(description = "用户状态")
        private int u_status;


}
