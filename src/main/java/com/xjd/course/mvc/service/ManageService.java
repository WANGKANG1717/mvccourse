package com.xjd.course.mvc.service;

import com.xjd.course.mvc.dto.RolePermissionDto;
import com.xjd.course.mvc.dto.UserRoleDto;
import com.xjd.course.mvc.dto.UserRoleNumDto;
import com.xjd.course.mvc.model.*;
import com.xjd.course.mvc.repository.ManageRepository;
import com.xjd.course.mvc.repository.RoleRepository;
import com.xjd.course.mvc.repository.SimpleManageRepository;
import com.xjd.course.mvc.repository.UserRoleRepository;
import com.xjd.course.mvc.repository.RolePermisssionRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;



@Service
public class ManageService {

    @Resource
    private ManageRepository manageRepository;
    @Resource
    private SimpleManageRepository simpleManageRepository;
    @Resource
    private UserRoleRepository userRoleRepository;
    @Resource
    private RoleRepository roleRepository;
    @Resource
    private RolePermisssionRepository rolePermissionRepository;



    /*
     * 参数:当前页数page,每页显示的文章数size
     * 返回：管理员可看到的用户与用户角色列表
     * 功能:按照用户注册时间排序，且进行了分页处理
     * */
    public UserRoleNumDto findUserRoleMange(Integer page, Integer size) {
        System.out.println("size: " + size + " page: " + page );
        Integer pagenum = page * size;
        List<Object[]> rawPage = manageRepository.findUserRoleMange(pagenum, size);

//        int i = 0;
////        打印rawPage的内容
//        for (Object[] obj : rawPage) {
//            System.out.println("第" + i + "行数据：");
//
//            for (Object o : obj) {
//                System.out.println(o);
//            }
//            System.out.println("");
//            i++;
//        }
        List<UserRoleDto> dtos = rawPage.stream()
                .map(obj -> new UserRoleDto(
                        (int) obj[0],
                        (String) obj[1],
                        (String) obj[2],
                        (String) "***",
                        (String) "***",
                        (int) obj[5],
                        (int) obj[6],
                        (LocalDateTime) convertTimestampToLocalDateTime(obj[7]),
                        (int) obj[8],
                        (String) obj[9],
                        convertStringToIntArray((String) obj[10]),  // 将r_id字符串转换为int数组
                        convertStringToStringArray((String) obj[11])
                ))
                .collect(Collectors.toList());

        Integer dtos_num = manageRepository.findUserRoleMangeNum().size();

        return new UserRoleNumDto(dtos_num, dtos);

    }

    public static LocalDateTime convertTimestampToLocalDateTime(Object obj) {
        if (obj instanceof Timestamp) {
            Timestamp timestamp = (Timestamp) obj;
            return timestamp.toLocalDateTime();
        }
        return null; // 如果obj不是Timestamp类型，则返回null或者抛出异常
    }

    private int[] convertStringToIntArray(String str) {
        if (str == null || str.isEmpty()) {
            return new int[0];
        }
        return Arrays.stream(str.split(","))
                .map(String::trim)
                .mapToInt(Integer::parseInt)
                .toArray();
    }

    private String[] convertStringToStringArray(String str) {
        if (str == null || str.isEmpty()) {
            return new String[0];
        }
        return Arrays.stream(str.split(","))
                .map(String::trim)
                .toArray(String[]::new);
    }


    public UserRoleNumDto findUserRoleSuperMange(Integer page, Integer size) {
//        Pageable pageable = PageRequest.of(page, size);
        Pageable pageable = PageRequest.of(page, size);
        System.out.println("size: " + size + " page: " + page );
        Integer pagenum = page * size;
        List<Object[]> rawPage = manageRepository.findUserRoleSuperManage(pagenum, size);

//        int i = 0;
////        打印rawPage的内容
//        for (Object[] obj : rawPage) {
//            System.out.println("第" + i + "行数据：");
//
//            for (Object o : obj) {
//                System.out.println(o);
//            }
//            System.out.println("");
//            i++;
//        }

//        return rawPage.map(obj -> new UserRoleDto(
//                (int) obj[0],
//                (String) obj[1],
//                (String) obj[2],
//                (String) "***",
//                (String) "***",
//                (int) obj[5],
//                (int) obj[6],
//                (LocalDateTime) convertTimestampToLocalDateTime(obj[7]),
//                (int) obj[8],
//                (String) obj[9],
//                convertStringToIntArray((String) obj[10]),  // 将r_id字符串转换为int数组
//                convertStringToStringArray((String) obj[11])  // 将r_name字符串转换为String数组
//                )
//        );
        List<UserRoleDto> dtos = rawPage.stream()
                .map(obj -> new UserRoleDto(
                        (int) obj[0],
                        (String) obj[1],
                        (String) obj[2],
                        (String) "***",
                        (String) "***",
                        (int) obj[5],
                        (int) obj[6],
                        (LocalDateTime) convertTimestampToLocalDateTime(obj[7]),
                        (int) obj[8],
                        (String) obj[9],
                        convertStringToIntArray((String) obj[10]),  // 将r_id字符串转换为int数组
                        convertStringToStringArray((String) obj[11])
                ))
                .collect(Collectors.toList());
        Integer dtos_num = manageRepository.findUserRoleSuperMangeNum().size();

        return new UserRoleNumDto(dtos_num, dtos);

    }

    /*
     * 参数:int u_id, String u_name, String u_about, String u_avatar, int u_coin, int u_exp, int u_status
     * 返回：无
     * 功能:普通管理员修改用户
     * */
    public void modifyUser(int u_id, String u_name, String u_about, String u_avatar, int u_coin, int u_exp, int u_status) {
        PureUser user = simpleManageRepository.findById(u_id).get();
        if (u_name != null) {
            user.setU_name(u_name);
        }
        if (u_about != null) {
            user.setU_about(u_about);
        }
        if (u_avatar != null) {
            user.setU_avatar(u_avatar);
        }
        if(u_coin != -1) {
            user.setU_coin(u_coin);
        }
        if(u_exp != -1){
            user.setU_exp(u_exp);
        }
        if(u_status != -1){
            user.setU_status(u_status);
        }
        simpleManageRepository.save(user);
    }

    /*
     * 参数:int u_id
     * 返回：无
     * 功能:根据用户id删除用户
     * */
    public void deleteUserByid(int u_id) {
        simpleManageRepository.deleteById(u_id);
    }

    /*
    * 参数:用户id
    * 返回：布尔值
    * 功能:判断用户是否存在
    * */
    public boolean isUserExist(int u_id) {
        return simpleManageRepository.existsById(u_id);
    }

    /*
     * 参数:用户id
     * 返回：布尔值
     * 功能:判断角色是否存在
     * */
    public boolean isRoleExist(int r_id) {
        return roleRepository.existsById(r_id);
    }

    /*
    * 参数:已经赋值了的UserRole对象
    * 返回:布尔值
    * 功能:判断是否存在用户角色
    * */
    public boolean isUserRoleExist(UserRole.UserRoleId userRoleId) {

        return userRoleRepository.existsById(userRoleId);
    }

    /*
    * 参数:已经赋值了的UserRole对象
    * 返回：无
    * 功能:赋予用户角色
    * */
    public void createUserRole(UserRole userRole) {

        userRoleRepository.save(userRole);
    }

    /*
     * 参数:已经赋值了的UserRole对象
     * 返回：无
     * 功能:删除用户角色
     * */
    public void deleteUserRole(UserRole userRole) {

        userRoleRepository.delete(userRole);
    }


    public List<RolePermissionDto> getRolePermission() {
        List<Object[]> rawData = roleRepository.getRolePermission();
        return rawData.stream()
                .map(obj -> new RolePermissionDto(
                        (int) obj[0],
                        (String) obj[1],
                        (int) obj[2],
                        (String) obj[3]))
                .collect(Collectors.toList());
    }

    public void createRolePermission(RolePermission rolePermission) {
        rolePermissionRepository.save(rolePermission);
    }

    public boolean isRolePermissionExist(RolePermission.RolePermissionId rolePermissionId) {
        return rolePermissionRepository.existsById(rolePermissionId);
    }


    public void deleteRolePermission(RolePermission rolePermission) {
        rolePermissionRepository.delete(rolePermission);
    }


}
