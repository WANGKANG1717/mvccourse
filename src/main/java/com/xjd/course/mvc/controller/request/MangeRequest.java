package com.xjd.course.mvc.controller.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "管理页面的请求")
public class MangeRequest {
    @Schema(description = "输入的用户id")
    private int u_id;

    @Schema(description = "输入的用户名")
    private String u_name;

    @Schema(description = "输入的用户密码")
    private String u_password;

    @Schema(description = "输入的当前用户id")
    private int u_self_id;

    @Schema(description = "输入的当前用户密码")
    private String u_self_password;

    @Schema(description = "用户简介")
    private String u_about;

    @Schema(description = "用户头像")
    private String u_avatar;

    @Schema(description = "用户代币")
    private int u_coin= -1;

    @Schema(description = "用户经验")
    private int u_exp= -1;

    @Schema(description = "用户状态")
    private int u_status= -1;

    @Schema(description = "当前页数")
    private Integer page;

    @Schema(description = "每页显示的用户数")
    private Integer size;

    @Schema(description = "输入的将要赋予的角色")
    private int r_add_id;

    @Schema(description = "输入的将要赋予的权限")
    private int p_add_id;

    @Schema(description = "输入的将要修改为的角色数组")
    private int[] r_id_list;

    @Schema(description = "输入的将要修改为的权限数组")
    private int[] p_id_list;

    @Schema(description = "输入的要修改权限角色")
    private int rr_id;

    @Schema(description = "输入的角色")
    private String r_id;
}
