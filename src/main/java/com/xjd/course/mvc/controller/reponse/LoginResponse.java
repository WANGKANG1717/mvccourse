package com.xjd.course.mvc.controller.reponse;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "管理页面的返回参数")
public class LoginResponse {
    private boolean success;
    private String errMsg;
    private int code;
    private LoginData data;

    public LoginResponse(boolean success, String errMsg, int code) {
        this.success = success;
        this.errMsg = errMsg;
        this.code = code;
    }

    public LoginResponse(boolean success, LoginData data, int code) {
        this.success = success;
        this.data = data;
        this.code = code;
    }
//
//    public String getU_status() {
//        return null;
//    }
//
//    public Object getU_role() {
//        return null;
//    }

    // Getters and Setters
}