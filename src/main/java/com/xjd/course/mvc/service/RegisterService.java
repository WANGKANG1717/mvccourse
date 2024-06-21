package com.xjd.course.mvc.service;

import com.xjd.course.mvc.model.Email;
import com.xjd.course.mvc.model.PureUser;
import com.xjd.course.mvc.repository.SimpleManageRepository;
import com.xjd.course.mvc.model.UserRole;
import com.xjd.course.mvc.repository.UserRegisterRepository;
import com.xjd.course.mvc.repository.EmailSendRepository;
import com.xjd.course.mvc.repository.UserRoleRepository;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;

@Service
public class RegisterService {

    @Resource
    private UserRegisterRepository userRegisterRepository;

    @Resource
    private EmailSendRepository emailSendRepository;

    @Resource
    private UserRoleRepository userRoleRepository;
    /*
     * 参数:用户邮箱
     * 输出:是否重复
     * 功能:判断用户邮箱是否重复
     * */
    public boolean isUEmailExist(String uEmail) {
        return userRegisterRepository.findByUEmail(uEmail) != null;
    }

    /*
     * 参数:用户名称
     * 输出:是否重复
     * 功能:判断用户名称是否重复
     * */
    public boolean isUNameExist(String uName) {
        return userRegisterRepository.findByUName(uName) != null;
    }

    /*
     * 参数:邮件, 验证码
     * 输出:验证码
     * 功能:在email表中新建一个邮件记录
     * */
    public void createEmailRecord(String email, String verifyCode) {
        int maxId = -1;
        if (emailSendRepository.findMaxId() != null) {
            maxId = emailSendRepository.findMaxId();
        }
        if (maxId == Integer.MAX_VALUE) {
            throw new RuntimeException("wrong max id");
        }
        Email emailEntity = new Email();
        emailEntity.setE_id(maxId + 1);
        emailEntity.setE_email(email);
        emailEntity.setE_verify_code(verifyCode);
        emailEntity.setE_status(0);
        emailEntity.setE_create_time(LocalDateTime.now());
        emailEntity.setE_modify_time(LocalDateTime.now());
        System.out.println(emailEntity.getE_id());
        emailSendRepository.save(emailEntity); // 保存记录到数据库
    }

    /*
     * 参数:邮件, 验证码
     * 输出:验证码
     * 功能:在email表中更新旧的验证码
     * */
    public void updateEmailVCode(String email, String verifyCode) {
        int updatedCount = emailSendRepository.updateVerifyCodeByEmail(email, verifyCode);
        if (updatedCount == 0) {
            // 没有找到匹配的记录，可以抛出异常或进行其他处理
            throw new RuntimeException("No email record found for the given email address.");
        }
    }

    /*
     * 参数:邮件，姓名，密码，验证码
     * 输出:验证码
     * 功能:在email表中更新旧的验证码
     * */
    public void registerUser(String u_email, String u_name, String u_password, String verify_code) {
        // 验证验证码
        if (emailSendRepository.existsByEEmailAndECode(u_email, verify_code) == 0) {
            throw new IllegalArgumentException("验证码不正确或已过期");
        }
        // 检查邮箱和用户名是否已存在
        if (userRegisterRepository.findByUEmail(u_email) != null) {
            throw new IllegalArgumentException("邮箱重复");
        }
        if (userRegisterRepository.findByUName(u_name) != null) {
            throw new IllegalArgumentException("用户名重复");
        }

        // 向user表增加一条新的user记录
        PureUser user = new PureUser();
        user.setU_email(u_email);
        user.setU_name(u_name);
        user.setU_password(u_password);
        user.setU_exp(0);
        user.setU_coin(0);
        userRegisterRepository.save(user);

        // 向user_role插入记录设置权限为用户
        UserRole.UserRoleId userRoleId = new UserRole.UserRoleId();
        userRoleId.setUId(user.getU_id());
        userRoleId.setRId(1);
        UserRole userRole = new UserRole(userRoleId);
        userRoleRepository.save(userRole);
    }

    /**
     * 参数:修改密码，验证码，邮箱
     * 输出:u_name
     * 功能:修改密码
     * */
    public String findPassword(String u_password,String e_verifcode,String u_email) {
        // 检查邮箱和用户名是否已存在
        if (userRegisterRepository.findByUEmail(u_email) == null) {
            throw new IllegalArgumentException("用户不存在");
        }

        // 验证验证码
        if (emailSendRepository.existsByEEmailAndECode(u_email, e_verifcode) == 0) {
            throw new IllegalArgumentException("验证码不正确或已过期");
        }
        PureUser user = userRegisterRepository.findByUemail(u_email).get();

        // 更新密码
        user.setU_password(u_password);
        userRegisterRepository.save(user);
        return  "userName: " + user.getU_name();
    }
}