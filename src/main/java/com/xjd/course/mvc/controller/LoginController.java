//package com.xjd.course.mvc.controller;
//
//import com.xjd.course.mvc.controller.reponse.LoginResponse;
//import com.xjd.course.mvc.model.User;
//import com.xjd.course.mvc.service.UserService;
//import org.apache.commons.lang3.StringUtils;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.RestController;
//
//import java.util.Collections;
//import java.util.HashMap;
//import java.util.Map;
//
//@RestController
//@RequestMapping("/v1")
//public class LoginController {
//
//    @Autowired
//    private UserService userService; // 假设你有一个UserService来处理业务逻辑
//
//    @GetMapping("/login")
//    public ResponseEntity<Map<String, Object>> login(@RequestParam(required = false) String u_name,
//                                                     @RequestParam(required = false) String u_password) {
//        Map<String, Object> response = new HashMap<>();
//
//        if (StringUtils.isBlank(u_name)) {
//            response.put("success", false);
//            response.put("errMsg", "姓名未输入");
//            response.put("code", 1);
//            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
//        }
//
//        if (StringUtils.isBlank(u_password)) {
//            response.put("success", false);
//            response.put("errMsg", "密码未输入");
//            response.put("code", 2);
//            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
//        }
//
//        LoginResponse user = userService.login(u_name, u_password);
//
//        if (user == null) {
//            response.put("success", false);
//            response.put("errMsg", "用户名或密码错误");
//            response.put("code", 3);
//            return new ResponseEntity<>(response, HttpStatus.UNAUTHORIZED);
//        }
//
//        if ("0".equals(user.getU_status())) {
//            response.put("success", false);
//            response.put("errMsg", "用户被封禁");
//            response.put("code", 4);
//            return new ResponseEntity<>(response, HttpStatus.FORBIDDEN);
//        }
//
//        response.put("success", true);
//        response.put("data", Collections.singletonMap("role", user.getU_role()));
//        return new ResponseEntity<>(response, HttpStatus.OK);
//    }
//}
package com.xjd.course.mvc.controller;

import com.xjd.course.mvc.controller.reponse.LoginResponse;
import com.xjd.course.mvc.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoginController {
    @Autowired
    private UserService userService;

    @CrossOrigin
    @GetMapping("v1/login")
    public LoginResponse login(
            @RequestParam String u_name,
            @RequestParam String u_password
    ) {
        return userService.login(u_name, u_password);
    }
}
