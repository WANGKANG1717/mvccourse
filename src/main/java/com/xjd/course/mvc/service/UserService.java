package com.xjd.course.mvc.service;

import com.xjd.course.mvc.controller.reponse.LoginData;
import com.xjd.course.mvc.controller.reponse.LoginResponse;
import com.xjd.course.mvc.controller.reponse.UserResponse;
import com.xjd.course.mvc.controller.request.UserUpdateRequest;
import com.xjd.course.mvc.model.PureUser;
import com.xjd.course.mvc.model.User;
import com.xjd.course.mvc.repository.SimpleManageRepository;
import com.xjd.course.mvc.repository.UserInfoRepository;
import com.xjd.course.mvc.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;



@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;


    public List<Integer> getRoleIdsForUser(int userId) {
        String roleIdsString = userRepository.getRole(userId);

        if (roleIdsString == null || roleIdsString.isEmpty()) {
            return Collections.emptyList();
        }

        // Parse the comma-separated string into a list of integers
        return Arrays.stream(roleIdsString.split(","))
                .map(String::trim)
                .map(Integer::parseInt)
                .collect(Collectors.toList());
    }

    public LoginResponse login(String uName, String uPassword) {

        if (uName == null || uName.isEmpty()) {
            return new LoginResponse(false, "姓名未输入", 1);
        }

        if (uPassword == null || uPassword.isEmpty()) {
            return new LoginResponse(false, "密码未输入", 2);
        }

        PureUser user = userRepository.findByUName(uName,uPassword);

        if (user == null) {
            return new LoginResponse(false, "用户名或密码错误", 3);
        }

        if (user.getU_status() == 1) {
            return new LoginResponse(false, "用户被封禁", 4);
        }


        List<Integer> role_num =  getRoleIdsForUser(user.getU_id());


        if (user.getU_password().equals(uPassword)) {
            return new LoginResponse(true, new LoginData(user.getU_id(),role_num,uPassword), 0);
        } else {
            return new LoginResponse(false, "用户名或密码错误", 3);
        }
    }

    @Resource
    private UserInfoRepository userInfoRepository;

    /**
     * 参数:
     *   int u_id - 用户ID
     *   String u_password - 用户密码
     * 返回:
     *   List<UserResponse> - 包含用户信息的列表
     * 功能:
     *   根据用户ID和密码查询用户信息，并将结果封装为 UserResponse 对象列表
     */
    public List<UserResponse> findUserInfo(int u_id, String u_password) {
        List<Object[]> results = userInfoRepository.findUserInfo(u_id, u_password);

        List<UserResponse> userResponses = new ArrayList<>();
        for (Object[] result : results) {
            UserResponse userResponse = UserResponse.builder()
                    .u_id((Integer) result[0])
                    .u_name((String) result[1])
                    .u_email((String) result[2])
                    .u_about((String) result[3])
                    .u_avatar((String) result[4])
                    .u_coin((Integer) result[5])
                    .u_exp((Integer) result[6])
                    .r_id((Integer) result[7])
                    .r_name((String) result[8])
                    .u_status((Integer) result[9])
                    .build();
            userResponses.add(userResponse);
        }
        return userResponses;
    }

    @Resource
    private SimpleManageRepository simpleManageRepository;

    /**
     * 参数:
     *   int u_id - 用户ID
     *   UserUpdateRequest userUpdateRequest - 包含要更新的用户信息的请求对象
     * 返回:
     *   void
     * 功能:
     *   根据用户ID更新用户信息
     */
    public void updateUserInfo(int u_id, UserUpdateRequest userUpdateRequest) {
//        PureUser user = userInfoRepository.findById(u_id).get();
        PureUser user = simpleManageRepository.findById(u_id).get();
        if (userUpdateRequest.getU_name() != null) {
            user.setU_name(userUpdateRequest.getU_name());
        }
        if (userUpdateRequest.getU_password() != null) {
            user.setU_password(userUpdateRequest.getU_password());
        }
        if (userUpdateRequest.getU_about() != null) {
            user.setU_about(userUpdateRequest.getU_about());
        }
        if (userUpdateRequest.getU_avatar() != null) {
            user.setU_avatar(userUpdateRequest.getU_avatar());
        }
        simpleManageRepository.save(user);
    }

    /**
     * 参数:int u_id
     * 返回：无
     * 功能:根据用户id删除用户
     * */
    public void deleteUserSelf(int u_id) {
        simpleManageRepository.deleteById(u_id);
    }


    public String getNameById(int userId) {
        return userRepository.getName(userId);
    }

    public String getAvatarById(int userId) {
        return userRepository.getAvatar(userId);
    }
}
