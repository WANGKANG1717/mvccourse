package com.xjd.course.mvc.controller;

import com.xjd.course.mvc.common.Result;
import com.xjd.course.mvc.controller.reponse.UserResponse;
import com.xjd.course.mvc.controller.request.UserUpdateRequest;
import com.xjd.course.mvc.service.UserService;
import com.xjd.course.mvc.service.common.AuthorizationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@CrossOrigin
public class UserInfoController {

    @Autowired
    private AuthorizationService authorizationService;

    @Autowired
    private UserService userService;

    /**
     * 接口: v1/userInfoById
     * 方法: GET
     * 参数: 用户id(u_id), 用户密码(u_password)
     * 描述: 获取用户信息
     */
    @GetMapping("v1/userInfoById")
    public Result getUserInfoById(
            @RequestParam(value = "u_id", required = false) Integer u_id,
            @RequestParam(value = "u_password", required = false) String u_password
    ) {
        if (u_id == null) {
            return Result.failMSG("id 未输入");
        }
        if (u_password.trim().isEmpty()) {
            return Result.failMSG("密码未输入");
        }
        if (!authorizationService.isUserIdExist(u_id)) {
            return Result.failMSG("用户不存在");
        }
        if (!authorizationService.isUserAvailable(u_id)) {
            return Result.failMSG("用户已被封禁");
        }
        if (!authorizationService.isUserIdMatchPassword(u_id, u_password)) {
            return Result.failMSG("用户名或密码错误");
        }
        try {
            List<UserResponse> user_data = userService.findUserInfo(u_id, u_password);
            return Result.success(user_data);
        } catch (Exception e) {
            return Result.failMSG("服务端故障,故障原因: " + e.getMessage());
        }
    }

    /**
     * 接口: v1/updateUserInfo
     * 方法: PUT
     * 参数: Param: u_id, u_password, Body:需要修改的用户项
     * 描述: 修改用户信息
     */
    @PutMapping("v1/updateUserInfo")
    public Result updateUserInfo(
            @RequestParam(value = "u_id", required = false) Integer u_id,
            @RequestParam(value = "u_password", required = false) String u_password,
            @RequestBody UserUpdateRequest userUpdateRequest
    ) {
        if (u_id == null) {
            return Result.failMSG("id 未输入");
        }
        if (u_password == null || u_password.trim().isEmpty()) {
            return Result.failMSG("密码未输入");
        }
        if (!authorizationService.isUserIdExist(u_id)) {
            return Result.failMSG("id 不存在");
        }
        if (!authorizationService.isUserAvailable(u_id)) {
            return Result.failMSG("用户已封禁");
        }
        if (!authorizationService.isUserIdMatchPassword(u_id, u_password)) {
            return Result.failMSG("用户名或密码错误");
        }
        if (userUpdateRequest == null || (userUpdateRequest.getU_name() == null && userUpdateRequest.getU_password() == null && userUpdateRequest.getU_about() == null)) {
            return Result.failMSG("需要修改的用户项未输入");
        }
        try {
            userService.updateUserInfo(u_id, userUpdateRequest);
            return Result.success();
        } catch (Exception e) {
            return Result.failMSG("服务端故障,故障原因: " + e.getMessage());
        }
    }

    /**
     * 接口: v1/deleteUserSelf
     * 方法: Delete
     * 参数: Param: u_id, u_password
     * 描述: 注销用户
     */
    @DeleteMapping("v1/deleteUserSelf")
    public Result deleteUserSelf(
            @RequestParam(value = "u_id", required = false) Integer u_id,
            @RequestParam(value = "u_password", required = false) String u_password
    ) {
        if (u_id == null) {
            return Result.failMSG("id 未输入");
        }
        if (u_password == null || u_password.trim().isEmpty()) {
            return Result.failMSG("密码未输入");
        }
        if (!authorizationService.isUserIdExist(u_id)) {
            return Result.failMSG("id 不存在");
        }
        if (!authorizationService.isUserAvailable(u_id)) {
            return Result.failMSG("用户已封禁");
        }
        if (!authorizationService.isUserIdMatchPassword(u_id, u_password)) {
            return Result.failMSG("用户名或密码错误");
        }

        try {
            userService.deleteUserSelf(u_id);
            return Result.success(true);
        } catch (Exception e) {
            return Result.failMSG("服务端故障,故障原因: " + e.getMessage());
        }
    }

    /**
     * 接口: v1/getAvatarById
     * 方法: get
     * 参数: Param: id, password
     * 描述: 获取头像
     */
    @CrossOrigin
    @GetMapping("v1/getAvatarById")
    public Result getAvatarById(
            @RequestParam("id") int id,
            @RequestParam(value = "password", required = false) String password
    ) {
        if (!authorizationService.isUserIdMatchPassword(id, password)) {
            return Result.failMSG("用户名或密码错误");
        }
        return Result.success(userService.getAvatarById(id));
    }
}