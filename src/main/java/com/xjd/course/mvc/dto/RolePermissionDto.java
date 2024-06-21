package com.xjd.course.mvc.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RolePermissionDto {
    private int r_id;
    private String r_name;
    private int p_id;
    private String p_name;
}