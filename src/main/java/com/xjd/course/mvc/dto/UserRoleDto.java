package com.xjd.course.mvc.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class UserRoleDto {
    private int u_id;
    private String u_name;
    private String u_about;
    private String u_email;
    private String u_password;
    private int u_exp;
    private int u_coin;
    private LocalDateTime u_createTime;
    private int u_status;
    private String u_avatar;
    private int[] r_id;  // 修改为int数组
    private String[] r_name;  // 修改为String数组
}
