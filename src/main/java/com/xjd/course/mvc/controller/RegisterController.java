package com.xjd.course.mvc.controller;

import com.xjd.course.mvc.common.Result;
import com.xjd.course.mvc.controller.request.FindPasswordRequest;
import com.xjd.course.mvc.controller.request.VerificationCodeRequest;
import com.xjd.course.mvc.model.Email;
import com.xjd.course.mvc.repository.EmailSendRepository;
import com.xjd.course.mvc.service.RegisterService;
import com.xjd.course.mvc.service.common.MailService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import javax.annotation.Resource;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@RestController
public class RegisterController {

    @Resource
    private RegisterService registerServise;

    @Resource
    private EmailSendRepository emailSendRepository;

    @Resource
    private MailService mailService;

    /*
     * 接口: v1/isEmailRepeat
     * 方法: GET
     * 参数: uEmail
     * */
    @GetMapping("v1/isEmailRepeat/{uEmail}")
    public Result checkEmail(@PathVariable String uEmail) {
        if (registerServise.isUEmailExist(uEmail)) {
            return Result.failMSG("邮箱重复");
        } else {
            return Result.success("邮箱不重复");
        }
    }

    /*
     * 接口: v1/isNameRepeat
     * 方法: GET
     * 参数: uName
     * */
    @GetMapping("v1/isNameRepeat/{uName}")
    public Result checkName(@PathVariable String uName) {
        if (registerServise.isUNameExist(uName)) {
            return Result.failMSG("用户名重复");
        } else {
            return Result.success("用户名不重复");
        }
    }

    /*
    生成随机验证码
     */
    private String generateRandomCode() {
        // 实现生成6位随机数的逻辑，例如：
        String chars = "0123456789";
        StringBuilder code = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            int index = (int) (Math.random() * chars.length());
            code.append(chars.charAt(index));
        }
        return code.toString();
    }

    // 判断time2是否在time1的一分钟以内
    public static boolean isWithinOneMinute(LocalDateTime time1, LocalDateTime time2) {
        // 计算两个时间之间的差值
        Duration duration = Duration.between(time2, time1);
        // 判断时间差是否在一分钟以内
        return duration.getSeconds() <= 60;
    }

    /*
     * 接口: v1/addEmail
     * 方法: POST
     * 参数: e_email
     * */
    @PostMapping("v1/addEmail")
    public Result addEmail(@RequestBody VerificationCodeRequest verificationCodeRequest) {
        String e_email = verificationCodeRequest.getE_email();
        if (e_email == null || e_email.isEmpty()) {
            return Result.failMSG("邮箱未输入");
        }
        String EMAIL_PATTERN = "[a-zA-Z0-9]+@[A-Za-z0-9]+\\.[a-z0-9]+";
        Pattern pattern = Pattern.compile(EMAIL_PATTERN);
        Matcher matcher = pattern.matcher(e_email);
        if (!matcher.matches()) {
            return Result.failMSG("邮箱格式不正确");
        }
        LocalDateTime existingRecord = emailSendRepository.findDateByUEmail(e_email);
        if (existingRecord != null && (isWithinOneMinute(existingRecord, LocalDateTime.now()))) {
            return Result.failMSG("一分钟内已发送过验证码");
        }
        String result = generateRandomCode();
        System.out.println(result);

        // 发送邮件
         mailService.sendTextMailMessage(e_email,"请查收验证码","您的验证码为" + result);

        // 如果email表中有该email记录，更新验证码
        if (existingRecord != null) {
            registerServise.updateEmailVCode(e_email, result);
            // 如果email表中没有该email记录，创建一条新的记录
        } else {
            registerServise.createEmailRecord(e_email, result);
        }
        return Result.success(null);
    }

    /*
     * 接口: v1/register
     * 方法: POST
     * 参数: uName
     * */
    @PostMapping("v1/register")
    public Result register(@RequestBody Map<String, String> requestBody) {
        String u_email = requestBody.get("u_email");
        String u_name = requestBody.get("u_name");
        String u_password = requestBody.get("u_password");
        String verify_code = requestBody.get("verify_code");
        try {
            registerServise.registerUser(u_email, u_name, u_password, verify_code);
            return Result.success("注册成功");
        } catch (IllegalArgumentException e) {
            return Result.failMSG(e.getMessage());
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return Result.failMSG("注册失败");
        }
    }



    /**
     * 接口: v1/Email
     * 方法: POST
     * 参数: u_email
     * 功能：发送邮箱验证码 api
     * */
    @PostMapping("v1/email")
    public Result Email(@RequestBody VerificationCodeRequest verificationCodeRequest) {
        String e_email = verificationCodeRequest.getU_email();
        if (e_email == null || e_email.isEmpty()) {
            return Result.failMSG("邮箱未输入");
        }
        String EMAIL_PATTERN = "[a-zA-Z0-9]+@[A-Za-z0-9]+\\.[a-z0-9]+";
        Pattern pattern = Pattern.compile(EMAIL_PATTERN);
        Matcher matcher = pattern.matcher(e_email);
        if (!matcher.matches()) {
            return Result.failMSG("邮箱格式不正确");
        }
        LocalDateTime existingRecord = emailSendRepository.findDateByUEmail(e_email);
        if (existingRecord != null && (isWithinOneMinute(existingRecord, LocalDateTime.now()))) {
            return Result.failMSG("一分钟内已发送过验证码");
        }
        String result = generateRandomCode();
        System.out.println(result);

        // 发送邮件
        mailService.sendTextMailMessage(e_email,"请查收验证码","您的验证码为" + result);

        // 如果email表中有该email记录，更新验证码
        if (existingRecord != null) {
            registerServise.updateEmailVCode(e_email, result);
            // 如果email表中没有该email记录，创建一条新的记录
        } else {
            registerServise.createEmailRecord(e_email, result);
        }
        return Result.success(null);
    }

    /**
     * 接口: v1/findPassword
     * 方法: PUT
     * 参数: u_password, e_verifcode, u_email
     * 输出:
     * success: true(修改成功) data:{userName: 用户名}
     * errMsg: "密码未输入"
     * errMsg: "验证码未输入"
     * errMsg: "邮箱未输入"
     * errMsg: "密码格式不正确"
     * errMsg: "验证码不正确或已过期"
     * 功能: 需要找回用户密码后，提醒用户名
     */
    @PutMapping("v1/findPassword")
    public Result findPassword(@RequestBody FindPasswordRequest findPasswordRequest) {
        String u_password = findPasswordRequest.getU_password();
        String e_verifcode = findPasswordRequest.getE_verifcode();
        String u_email = findPasswordRequest.getU_email();

        if (u_password == null || u_password.isEmpty()) {
            return Result.failMSG("密码未输入");
        }
        if (e_verifcode == null || e_verifcode.isEmpty()) {
            return Result.failMSG("验证码未输入");
        }
        if (u_email == null || u_email.isEmpty()) {
            return Result.failMSG("邮箱未输入");
        }

        String PASSWORD_PATTERN = "^(?=.*[0-9])(?=.*[a-zA-Z]).{8,}$";
        Pattern pattern = Pattern.compile(PASSWORD_PATTERN);
        Matcher matcher = pattern.matcher(u_password);
        if (!matcher.matches()) {
            return Result.failMSG("密码格式不正确");
        }

        try {
            String uname = registerServise.findPassword(u_password,e_verifcode,u_email);
            return Result.success(uname);
        } catch (Exception e) {
            return Result.failMSG("服务端故障,故障原因: " + e.getMessage());
        }
    }
}


