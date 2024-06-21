package com.xjd.course.mvc.controller.reponse;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class LoginData {
    private int u_id;
    private List<Integer> role;
    private String u_password;

    public LoginData(int u_id,List<Integer> role,String u_password) {
        this.u_id = u_id;
        this.role = role;
        this.u_password = u_password;
    }

    // Getters and Setters
}