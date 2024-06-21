package com.xjd.course.mvc.controller;

import com.xjd.course.mvc.controller.reponse.ManageResponse;
import com.xjd.course.mvc.common.Result;
import com.xjd.course.mvc.controller.reponse.PagedUsersResponse;
import com.xjd.course.mvc.controller.request.MangeRequest;
import com.xjd.course.mvc.dto.RolePermissionDto;
import com.xjd.course.mvc.dto.UserRoleDto;
import com.xjd.course.mvc.dto.UserRoleNumDto;
import com.xjd.course.mvc.model.RolePermission;
import com.xjd.course.mvc.service.ManageService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import javax.annotation.Resource;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.xjd.course.mvc.service.common.AuthorizationService;
import com.xjd.course.mvc.model.UserRole;

@RestController
public class ManageController {

    @Resource
    private ManageService manageService;

    @Resource
    private AuthorizationService authorizationService;

    /*
     * 接口: v1/getUsers
     * 方法: GET
     * 参数: 当前用户u_id,当前用户u_password,当前页数page,每页显示的用户数size
     * 描述: 按照用户的创建时间排序用户，并显示角色，且进行了分页处理
     * */
    @CrossOrigin
    @GetMapping("v1/getUsers")
    public Result getUsersPaged(
            @RequestParam("u_id") int u_id,
            @RequestParam("u_password") String u_password,
            @RequestParam("page") int page,
            @RequestParam("size") int size
    ) {
        // 确权，判断是否是普通管理员
        if(!authorizationService.isSimpleManager(u_id,u_password)){
            return Result.failMSG("权限不足");
        }

        if(!authorizationService.isUserAvailable(u_id)){
            return Result.failMSG("用户已被封禁");
        }

//        try {
//            List<ManageResponse> user_page_data = manageService.findUserRoleMange(page, size).stream()
//                    .map(user -> {  //将 ManagePaged流 对象映射为 ManageResponse 对象
//                        return ManageResponse.builder() //创建一个 ManageResponse 对象
//                                .u_id(user.getU_id())
//                                .u_name(user.getU_name())
//                                .u_about(user.getU_about())
//                                .u_exp(user.getU_exp())
//                                .u_coin(user.getU_coin())
//                                .r_id_array(user.getR_id())
//                                .r_name_array(user.getR_name())
//                                .u_createTime(user.getU_createTime())
//                                .u_status(user.getU_status())
//                                .u_avatar(user.getU_avatar())
//                                .build(); //结束 对 ArticleDetailResponse 对象的构建
//                    }).collect(Collectors.toList()); //将映射后的 ArticleDetailResponse 对象收集到一个列表中
//            return Result.success(user_page_data);
//        }
//        catch (Exception e){
//            return Result.failMSG("服务端故障,故障原因: " + e.getMessage());
//        }
//
        try {
            UserRoleNumDto userRoleNumDto = manageService.findUserRoleMange(page, size);

            Integer totalElements = userRoleNumDto.getTotalElements();
            List<UserRoleDto> user_paged_data = userRoleNumDto.getUsers();

            // 转换为 ManageResponse 对象列表
            List<ManageResponse> user_page_data = user_paged_data.stream()
                .map(user -> ManageResponse.builder()
                        .u_id(user.getU_id())
                        .u_name(user.getU_name())
                        .u_about(user.getU_about())
                        .u_exp(user.getU_exp())
                        .u_coin(user.getU_coin())
                        .r_id_array(user.getR_id())
                        .r_name_array(user.getR_name())
                        .u_createTime(user.getU_createTime())
                        .u_status(user.getU_status())
                        .u_avatar(user.getU_avatar())
                        .build())
                .collect(Collectors.toList());

            PagedUsersResponse pagedUsersResponse = new PagedUsersResponse(totalElements,user_page_data);

            return Result.success(pagedUsersResponse);
        }catch (Exception e){
            return Result.failMSG("服务端故障,故障原因: " + e.getMessage());
        }

    }

    /*
     * 接口: v1/getUserRole
     * 方法: GET
     * 参数: 当前页数page,每页显示的用户数size
     * 描述: 按照用户的创建时间排序用户，并显示角色，且进行了分页处理
     * */
    @CrossOrigin
    @GetMapping("v1/getUserRole")
    public Result getUsersRolesPage(
            @RequestParam("u_id") int u_id,
            @RequestParam("u_password") String u_password,
            @RequestParam("page") int page,
            @RequestParam("size") int size
    ) {
        // 确权，判断是否是普通管理员
        if(!authorizationService.isSuperManager(u_id,u_password)){
            return Result.failMSG("权限不足");
        }
        if(!authorizationService.isUserAvailable(u_id)){
            return Result.failMSG("用户已被封禁");
        }

        try {
            UserRoleNumDto userRoleNumDto = manageService.findUserRoleSuperMange(page, size);

            Integer totalElements = userRoleNumDto.getTotalElements();
            List<UserRoleDto> user_paged_data = userRoleNumDto.getUsers();

//            List<ManageResponse> user_role_page_data = manageService.findUserRoleSuperMange(page, size).stream()
//                    .map(user -> {  //将 ManagePaged流 对象映射为 ManageResponse 对象
//                        return ManageResponse.builder() //创建一个 ManageResponse 对象
//                                .u_id(user.getU_id())
//                                .u_name(user.getU_name())
//                                .u_about(user.getU_about())
//                                .u_exp(user.getU_exp())
//                                .u_coin(user.getU_coin())
//                                .u_avatar(user.getU_avatar())
//                                .u_status(user.getU_status())
//                                .u_createTime(user.getU_createTime())
//                                .r_id_array(user.getR_id())
//                                .r_name_array(user.getR_name())
//                                .build(); //结束 对 ArticleDetailResponse 对象的构建
//                    }).collect(Collectors.toList()); //
            // 转换为 ManageResponse 对象列表
            List<ManageResponse> user_page_data = user_paged_data.stream()
                    .map(user -> ManageResponse.builder()
                            .u_id(user.getU_id())
                            .u_name(user.getU_name())
                            .u_about(user.getU_about())
                            .u_exp(user.getU_exp())
                            .u_coin(user.getU_coin())
                            .r_id_array(user.getR_id())
                            .r_name_array(user.getR_name())
                            .u_createTime(user.getU_createTime())
                            .u_status(user.getU_status())
                            .u_avatar(user.getU_avatar())
                            .build())
                    .collect(Collectors.toList());

            PagedUsersResponse pagedUsersResponse = new PagedUsersResponse(totalElements,user_page_data);

            return Result.success(pagedUsersResponse);
        }
        catch (Exception e){
            return Result.failMSG("服务端故障,故障原因: " + e.getMessage());
        }
    }

    /*
     * 接口: v1/modifyUser
     * 方法: PUT
     * 参数: 用户所有可能的信息 ， 管理员u_self_id,管理员u_self_password
     * 描述: 后端需要根据当前u_self_id和u_self_password来进行一次确权
     * */
    @CrossOrigin
    @PutMapping("v1/modifyUser")
    public Result modifyUser(
            @RequestBody MangeRequest mangeRequest
    ){
        // 确权，判断是否具有修改全部用户信息的权限
        if(!authorizationService.isAbleModifyAll(mangeRequest.getU_self_id(),mangeRequest.getU_self_password())){
            return Result.failMSG("权限不足");
        }

        if(!manageService.isUserExist(mangeRequest.getU_id())){
            return Result.failMSG("要修改的用户不存在");
        }

        if(authorizationService.isSuperManagerById(mangeRequest.getU_id())){
            return Result.failMSG("不能修改超级管理员的信息");
        }

        if(mangeRequest.getU_status()!=-1 && authorizationService.isSimpleManagerById(mangeRequest.getU_id())){
            return Result.failMSG("普通管理员不能修改普通管理员的用户状态");
        }


        if(!authorizationService.isUserAvailable(mangeRequest.getU_self_id())){
            return Result.failMSG("用户已被封禁");
        }

        try {
            manageService.modifyUser(
                    mangeRequest.getU_id(),
                    mangeRequest.getU_name(),
                    mangeRequest.getU_about(),
                    mangeRequest.getU_avatar(),
                    mangeRequest.getU_coin(),
                    mangeRequest.getU_exp(),
                    mangeRequest.getU_status()
            );
        }
        catch (Exception e){
            return Result.failMSG("服务端故障,故障原因: " + e.getMessage());
        }


        return Result.success("修改成功");
    }

    /*
     * 接口: v1/deleteUserByid
     * 方法: DELETE
     * 参数: 用户u_id ， 管理员u_self_id,管理员u_self_password
     * 描述: 后端需要根据当前u_self_id和管理员u_self_password来进行一次确权
     * */
    @CrossOrigin
    @DeleteMapping("v1/deleteUserByid")
    public Result deleteUserByid(
            @RequestBody MangeRequest mangeRequest
    ){
        // 确权，判断是否具有修改全部用户信息的权限
        if(!authorizationService.isAbleModifyAll(mangeRequest.getU_self_id(),mangeRequest.getU_self_password())){
            return Result.failMSG("权限不足");
        }

        if(authorizationService.isSuperManagerById(mangeRequest.getU_id())){
            return Result.failMSG("不能删除超级管理员的信息");
        }

        if (mangeRequest.getU_id() == mangeRequest.getU_self_id()){
            return Result.failMSG("不能删除自己");
        }

        if (authorizationService.isSimpleManagerById(mangeRequest.getU_id())){
            return Result.failMSG("普通管理员不能删除普通管理员");
        }

        if(!authorizationService.isUserAvailable(mangeRequest.getU_self_id())){
            return Result.failMSG("用户已被封禁");
        }

        try {
            manageService.deleteUserByid(mangeRequest.getU_id());
        }
        catch (Exception e){
            return Result.failMSG("服务端故障,故障原因: " + e.getMessage());
        }

        return Result.success("删除成功");
    }

    /*
     * 接口: v1/modifyUserRole
     * 方法: GET
     * 参数: u_id,将赋予的角色r_id_list数组,管理员u_self_id,管理员u_self_password
     * */
    @CrossOrigin
    @PutMapping("v1/modifyUserRole")
    public Result modifyUserRole(
            @RequestBody MangeRequest mangeRequest
    ){
        // 确权，判断是否具有修改全部用户信息的权限
        if(!authorizationService.isSuperManager(mangeRequest.getU_self_id(),mangeRequest.getU_self_password())){
            return Result.failMSG("权限不足");
        }

        if(!manageService.isUserExist(mangeRequest.getU_id())){
            return Result.failMSG("用户不存在");
        }

        if(!authorizationService.isUserAvailable(mangeRequest.getU_self_id())){
            return Result.failMSG("用户已被封禁");
        }

        System.out.println("role_list: "+ Arrays.toString(mangeRequest.getR_id_list()));

        boolean containsThree = false;
        for (int num : mangeRequest.getR_id_list()) {
            if (num == 3) {
                containsThree = true;
                break;
            }
        }
        //如果r_id_list含有3，返回 不可赋予超级管理员权限
        if(containsThree){
            return Result.failMSG("不可赋予超级管理员权限");
        }
        //如果数组为空，返回 不可赋予空角色
        if(mangeRequest.getR_id_list().length == 0){
            return Result.failMSG("不可赋予空角色");
        }

        try {
            Boolean user_was_simpleUser = authorizationService.isSimpleUserById(mangeRequest.getU_id());
            Boolean user_was_simpleManager = authorizationService.isSimpleManagerById(mangeRequest.getU_id());
            Boolean user_was_superManager = authorizationService.isSuperManagerById(mangeRequest.getU_id());

            if(mangeRequest.getR_id_list().length == 1){
                if(mangeRequest.getR_id_list()[0]==1){    // role_list: [1]
                    manageService.createUserRole(new UserRole(new UserRole.UserRoleId(mangeRequest.getU_id(), 1)));
                    if(user_was_simpleManager){ //[2]->[1]
                        System.out.println("[2]->[1]或者[1,2]->[1]");
                        manageService.deleteUserRole(new UserRole(new UserRole.UserRoleId(mangeRequest.getU_id(), 2)));
                    }

                }
                if(mangeRequest.getR_id_list()[0]==2){  // role_list: [2]
                    manageService.createUserRole(new UserRole(new UserRole.UserRoleId(mangeRequest.getU_id(), 2)));
                    if(user_was_simpleUser){ // [1]->[2]
                        System.out.println("[1]->[2]或者[1,2]->[2]");
                        manageService.deleteUserRole(new UserRole(new UserRole.UserRoleId(mangeRequest.getU_id(), 1)));
                    }
                }
                if(mangeRequest.getR_id_list()[0]==3){
                    return Result.failMSG("不可赋予超级管理员权限");

                }

            }
            else if(mangeRequest.getR_id_list().length == 2){ // role_list: [1,2]
                System.out.println("测试进入:"+user_was_simpleUser+" , "+user_was_simpleManager+" , "+user_was_superManager);
                if(!user_was_simpleUser){ //如果原本不是普通用户且要赋予普通用户 [2]->[1,2]
                    System.out.println("测试新增1");
                    manageService.createUserRole(new UserRole(new UserRole.UserRoleId(mangeRequest.getU_id(), 1)));
                }
                if(!user_was_simpleManager){ //如果原本不是普通管理员且要赋予普通管理员 [1]->[1,2]
                    System.out.println("测试新增2");
                    manageService.createUserRole(new UserRole(new UserRole.UserRoleId(mangeRequest.getU_id(), 2)));
                }
            }
            //manageService.modifyUserRole(mangeRequest.getU_id(),mangeRequest.getR_id());
        }
        catch (Exception e){
            return Result.failMSG("服务端故障,故障原因: " + e.getMessage());
        }
        return Result.success("修改成功");


    }

    /*
     * 接口: v1/addUserRole
     * 方法: POST
     * 参数: 用户u_id,将赋予的角色r_add_id,管理员u_self_id,管理员u_self_password
     * 描述: 后端需要根据当前超级管理员的u_self_id和u_self_password来进行一次确权
     * */
    @CrossOrigin
    @PostMapping("v1/addUserRole")
    public Result addUserRole(
            @RequestBody MangeRequest mangeRequest
    ){
        // 确权，判断是否具有修改全部用户信息的权限
        if(!authorizationService.isSuperManager(mangeRequest.getU_self_id(),mangeRequest.getU_self_password())){
            return Result.failMSG("权限不足");
        }

        if(!authorizationService.isUserAvailable(mangeRequest.getU_self_id())){
            return Result.failMSG("用户已被封禁");
        }

        if(!manageService.isUserExist(mangeRequest.getU_id())){
            return Result.failMSG("用户不存在");
        }
        // mangeRequest.getR_add_id()只可以为1,2
        if(mangeRequest.getR_add_id() != 1 && mangeRequest.getR_add_id() != 2){
            return Result.failMSG("将赋予的角色id不合法");
        }

        try {
            UserRole.UserRoleId userRoleId = new UserRole.UserRoleId(mangeRequest.getU_id(), mangeRequest.getR_add_id());
            UserRole newUserRole = new UserRole(userRoleId);
            manageService.createUserRole(newUserRole);
        }
        catch (Exception e){
            return Result.failMSG("服务端故障,故障原因: " + e.getMessage());
        }

        return Result.success("添加成功");
    }

    /*
     * 接口: v1/deleteUserRole
     * 方法: POST
     * 参数: 用户u_id,将删除的角色r_add_id,超级管理员u_self_id,超级管理员u_self_password
     * 描述: 后端需要根据当前超级管理员的u_self_id和u_self_password来进行一次确权
     * */
    @CrossOrigin
    @DeleteMapping("v1/deleteUserRole")
    public Result deleteUserRole(
            @RequestBody MangeRequest mangeRequest
    ){
        // 确权，判断是否具有修改全部用户信息的权限
        if(!authorizationService.isSuperManager(mangeRequest.getU_self_id(),mangeRequest.getU_self_password())){
            return Result.failMSG("权限不足");
        }

        if(!authorizationService.isUserAvailable(mangeRequest.getU_self_id())){
            return Result.failMSG("用户已被封禁");
        }

        if(!manageService.isUserExist(mangeRequest.getU_id())){
            return Result.failMSG("用户不存在");
        }
        // mangeRequest.getR_add_id()只可以为1,2
        if(mangeRequest.getR_add_id() != 1 && mangeRequest.getR_add_id() != 2){
            return Result.failMSG("将删除的角色id不合法");
        }

        UserRole.UserRoleId userRoleId = new UserRole.UserRoleId(mangeRequest.getU_id(), mangeRequest.getR_add_id());
        UserRole newUserRole = new UserRole(userRoleId);
        if(!manageService.isUserRoleExist(userRoleId)){
            return Result.failMSG("用户角色不存在");
        }

        try {
            manageService.deleteUserRole(newUserRole);
        }
        catch (Exception e){
            return Result.failMSG("服务端故障,故障原因: " + e.getMessage());
        }

        return Result.success("删除成功");
    }

    /*
     * 接口: v1/getRolePermission
     * 方法: GET
     * 参数: 当前超级管理员的u_id,u_password
     * */
    @CrossOrigin
    @GetMapping("v1/getRolePermission")
    public Result getRolePermission(
            @RequestParam("u_id") int u_id,
            @RequestParam("u_password") String u_password
    ) {

        // 确权，判断是否具有修改全部用户信息的权限
        if (!authorizationService.isSuperManager(u_id, u_password)) {
            return Result.failMSG("权限不足");
        }


        if (!authorizationService.isUserAvailable(u_id)) {
            return Result.failMSG("用户已被封禁");
        }

//        if(!manageService.isUserExist(u_id)){
//            return Result.failMSG("用户不存在");
//        }
        try{
            List<RolePermissionDto> userRoles = manageService.getRolePermission();
//            List<Role> userRoles = manageService.getRolePermission();
//           打印 List<Role> userRoles
//            System.out.println("userRoles:");
//            int i = 0;
//            for (Role role : userRoles) {
//                System.out.println("第"+i +"个元素测试");
//                i = i+1;
//                System.out.println("r_id: "+role.getR_id());
//                System.out.println("r_name: "+role.getR_name());
//                System.out.println("p_id: "+role.getP_id());
//                System.out.println("p_name: "+role.getP_name());
//                System.out.println();
//            }
            List<ManageResponse> user_role_page_data = userRoles.stream()
                    .map(role -> {  //将 ManagePaged流 对象映射为 ManageResponse 对象
                        return ManageResponse.builder() //创建一个 ManageResponse 对象
                                .r_id(role.getR_id())
                                .r_name(role.getR_name())
                                .p_id(role.getP_id())
                                .p_name(role.getP_name())
                                .build(); //结束 对 ArticleDetailResponse 对象的构建
                    }).collect(Collectors.toList()); //
            return Result.success(user_role_page_data);
        }
        catch (Exception e){
            return Result.failMSG("服务端故障,故障原因: " + e.getMessage());
        }


    }


    /*
     * 接口: v1/modifyUserSuper
     * 方法: PUT
     * 参数: 用户所有可能的信息 ， 超级管理员u_self_id,超级管理员u_self_password
     * 描述: 后端需要根据当前u_self_id和u_self_password来进行一次确权
     * */
    @CrossOrigin
    @PutMapping("v1/modifyUserSuper")
    public Result modifyUserSuper(
            @RequestBody MangeRequest mangeRequest
    ) {
        // 确权，判断是否具有修改全部用户信息的权限
        if (!authorizationService.isSuperManager(mangeRequest.getU_self_id(), mangeRequest.getU_self_password())) {
            return Result.failMSG("权限不足");
        }

        if(!manageService.isUserExist(mangeRequest.getU_id())){
            return Result.failMSG("要修改的用户不存在");
        }

        if(mangeRequest.getU_status()!=-1 && authorizationService.isSuperManagerById(mangeRequest.getU_id())){
            return Result.failMSG("不能修改超级管理员的用户状态");
        }

        if (!authorizationService.isUserAvailable(mangeRequest.getU_self_id())) {
            return Result.failMSG("用户已被封禁");
        }

        try {
            manageService.modifyUser(
                    mangeRequest.getU_id(),
                    mangeRequest.getU_name(),
                    mangeRequest.getU_about(),
                    mangeRequest.getU_avatar(),
                    mangeRequest.getU_coin(),
                    mangeRequest.getU_exp(),
                    mangeRequest.getU_status()
            );
        }
        catch (Exception e){
            return Result.failMSG("服务端故障,故障原因: " + e.getMessage());
        }


        return Result.success("修改成功");
    }

    /*
     * 接口: v1/deleteUserSuper
     * 方法: DELETE
     * 参数: 用户id ， 超级管理员u_self_id,超级管理员u_self_password
     * 描述: 后端需要根据当前u_self_id和u_self_password来进行一次确权
     * */
    @CrossOrigin
    @DeleteMapping("v1/deleteUserSuper")
    public Result deleteUserSuper(
            @RequestBody MangeRequest mangeRequest
    ) {
        // 确权，判断是否具有修改全部用户信息的权限
        if (!authorizationService.isSuperManager(mangeRequest.getU_self_id(), mangeRequest.getU_self_password())) {
            return Result.failMSG("权限不足");
        }

        if (!manageService.isUserExist(mangeRequest.getU_id())) {
            return Result.failMSG("用户不存在");
        }

        if(authorizationService.isSuperManagerById(mangeRequest.getU_id())){
            return Result.failMSG("不能删除超级管理员");
        }

        if (mangeRequest.getU_id() == mangeRequest.getU_self_id()){
            return Result.failMSG("不能删除自己");
        }


        if (!authorizationService.isUserAvailable(mangeRequest.getU_self_id())) {
            return Result.failMSG("用户已被封禁");
        }

        try {
                manageService.deleteUserByid(mangeRequest.getU_id());
        } catch (Exception e) {
                return Result.failMSG("服务端故障,故障原因: " + e.getMessage());
        }

        return Result.success("删除成功");
    }

    /*
     * 接口: v1/modifyRolePerrmission
     * 方法: PUT
     * 参数: r_id,将赋予的角色p_id_list数组,管理员u_self_id,管理员u_self_password
     * */
    @CrossOrigin
    @PutMapping("v1/modifyRolePerrmission")
    public Result modifyRolePermission(
            @RequestBody MangeRequest mangeRequest
    ){
        // 确权，判断是否具有修改全部用户信息的权限
        if(!authorizationService.isSuperManager(mangeRequest.getU_self_id(),mangeRequest.getU_self_password())){
            return Result.failMSG("权限不足");
        }

//        System.out.println("rr_id: "+mangeRequest.getRr_id());
        if(!manageService.isRoleExist(mangeRequest.getRr_id())){
            return Result.failMSG("角色不存在");
        }

        if(!authorizationService.isUserAvailable(mangeRequest.getU_self_id())){
            return Result.failMSG("用户已被封禁");
        }

        System.out.println("role_list: "+ Arrays.toString(mangeRequest.getP_id_list()));

        boolean containsFour = false;
        for (int num : mangeRequest.getP_id_list()) {
            if (num == 4) {
                containsFour = true;
                break;
            }
        }
        //如果r_id_list含有4，返回 不可赋予超级管理员权限
        if(containsFour ){
            return Result.failMSG("不可赋予超级管理员权限");
        }
//        if( !authorizationService.isSuperManagerById((mangeRequest.getU_id()) && containsFour ){
//
//            return Result.failMSG("不可赋予超级管理员权限");
//        }


        try {
//            Boolean role_had_p1 = authorizationService.isAbleSimpleById(mangeRequest.getU_id());
//            Boolean role_had_p2 = authorizationService.isAbleModifySelfById(mangeRequest.getU_id());
//            Boolean role_had_p3 = authorizationService.isAbleModifyAllById(mangeRequest.getU_id());
//
//            System.out.println("role_had_p1: "+role_had_p1);
//            System.out.println("role_had_p2: "+role_had_p2);
//            System.out.println("role_had_p3: "+role_had_p3);

            if(mangeRequest.getP_id_list().length == 1) {
                if (mangeRequest.getP_id_list()[0] == 1) {    // role_list: [1]
                    manageService.createRolePermission(new RolePermission(new RolePermission.RolePermissionId(mangeRequest.getRr_id(), 1)));
                    manageService.deleteRolePermission(new RolePermission(new RolePermission.RolePermissionId(mangeRequest.getRr_id(), 2)));
                    manageService.deleteRolePermission(new RolePermission(new RolePermission.RolePermissionId(mangeRequest.getRr_id(), 3)));
                }
                if (mangeRequest.getP_id_list()[0] == 2) {  // role_list: [2]
                    manageService.createRolePermission(new RolePermission(new RolePermission.RolePermissionId(mangeRequest.getRr_id(), 2)));
                    manageService.deleteRolePermission(new RolePermission(new RolePermission.RolePermissionId(mangeRequest.getRr_id(), 1)));
                    manageService.deleteRolePermission(new RolePermission(new RolePermission.RolePermissionId(mangeRequest.getRr_id(), 3)));
                }
                if (mangeRequest.getP_id_list()[0] == 3) {
                    manageService.createRolePermission(new RolePermission(new RolePermission.RolePermissionId(mangeRequest.getRr_id(), 3)));
                    manageService.deleteRolePermission(new RolePermission(new RolePermission.RolePermissionId(mangeRequest.getRr_id(), 1)));
                    manageService.deleteRolePermission(new RolePermission(new RolePermission.RolePermissionId(mangeRequest.getRr_id(), 2)));
                }
            }
            else if (mangeRequest.getP_id_list().length == 2){
//                mangeRequest.getP_id_list()中没有1
//                System.out.println("mangeRequest.getP_id_list(): "+Arrays.toString(mangeRequest.getP_id_list()));
//                System.out.println("TEST1: "+ Arrays.stream(mangeRequest.getP_id_list()).anyMatch(id -> id == 1));
//                System.out.println("TEST2: "+ Arrays.stream(mangeRequest.getP_id_list()).anyMatch(id -> id == 2));
//                System.out.println("TEST3: "+ Arrays.stream(mangeRequest.getP_id_list()).anyMatch(id -> id == 3));

                if (!Arrays.stream(mangeRequest.getP_id_list()).anyMatch(id -> id == 1)) {
                    System.out.println("-> [2,3]");
                    manageService.createRolePermission(new RolePermission(new RolePermission.RolePermissionId(mangeRequest.getRr_id(), 2)));
                    manageService.createRolePermission(new RolePermission(new RolePermission.RolePermissionId(mangeRequest.getRr_id(), 3)));
                    manageService.deleteRolePermission(new RolePermission(new RolePermission.RolePermissionId(mangeRequest.getRr_id(), 1)));
                }
                else if (!Arrays.stream(mangeRequest.getP_id_list()).anyMatch(id -> id == 2)) {
                    System.out.println("->  [1,3]");
                    manageService.createRolePermission(new RolePermission(new RolePermission.RolePermissionId(mangeRequest.getRr_id(), 1)));
                    manageService.createRolePermission(new RolePermission(new RolePermission.RolePermissionId(mangeRequest.getRr_id(), 3)));
                    manageService.deleteRolePermission(new RolePermission(new RolePermission.RolePermissionId(mangeRequest.getRr_id(), 2)));
                }
                else if (!Arrays.stream(mangeRequest.getP_id_list()).anyMatch(id -> id == 3)) {
                    System.out.println("->  [1,2]");
                    manageService.createRolePermission(new RolePermission(new RolePermission.RolePermissionId(mangeRequest.getRr_id(), 1)));
                    manageService.createRolePermission(new RolePermission(new RolePermission.RolePermissionId(mangeRequest.getRr_id(), 2)));
                    manageService.deleteRolePermission(new RolePermission(new RolePermission.RolePermissionId(mangeRequest.getRr_id(), 3)));
                }
            }
            else if (mangeRequest.getP_id_list().length == 3){
                manageService.createRolePermission(new RolePermission(new RolePermission.RolePermissionId(mangeRequest.getRr_id(), 1)));
                manageService.createRolePermission(new RolePermission(new RolePermission.RolePermissionId(mangeRequest.getRr_id(), 2)));
                manageService.createRolePermission(new RolePermission(new RolePermission.RolePermissionId(mangeRequest.getRr_id(), 3)));
            }
        }
        catch (Exception e){
            return Result.failMSG("服务端故障,故障原因: " + e.getMessage());
        }
            return Result.success("修改成功");
    }

    /*
     * 接口: v1/addRolePermission
     * 方法: POST
     * 参数: 角色r_add_id,将赋予的权限p_add_id,管理员u_self_id,管理员u_self_password
     * 描述: 后端需要根据当前超级管理员的u_self_id和u_self_password来进行一次确权
     * */
    @CrossOrigin
    @PostMapping("v1/addRolePermission")
    public Result addRolePermission(
            @RequestBody MangeRequest mangeRequest
    ) {
        // 确权，判断是否具有修改全部用户信息的权限
        if (!authorizationService.isSuperManager(mangeRequest.getU_self_id(), mangeRequest.getU_self_password())) {
            return Result.failMSG("权限不足");
        }

        if (!authorizationService.isUserAvailable(mangeRequest.getU_self_id())) {
            return Result.failMSG("用户已被封禁");
        }


        // mangeRequest.getR_add_id()只可以为1,2
        if (mangeRequest.getR_add_id() != 1 && mangeRequest.getR_add_id() != 2) {
            return Result.failMSG("角色id不合法");
        }

        // manageRequest.getP_id() 只能为1,2,3
        if (mangeRequest.getP_add_id() != 1 && mangeRequest.getP_add_id() != 2 && mangeRequest.getP_add_id() != 3) {
            return Result.failMSG("将赋予的权限id不合法");
        }
        RolePermission.RolePermissionId rolePermissionId = new RolePermission.RolePermissionId(mangeRequest.getR_add_id(), mangeRequest.getP_add_id());
        RolePermission newRolePermission = new RolePermission(rolePermissionId);

        try {
            manageService.createRolePermission(newRolePermission);
        }
        catch (Exception e){
            return Result.failMSG("服务端故障,故障原因: " + e.getMessage());
        }

        return Result.success("添加成功");


    }

    /*
     * 接口: v1/deleteRolePermission
     * 方法: DELETE
     * 参数: 角色r_add_id,将赋予的权限p_add_id,超级管理员u_self_id,超级管理员u_self_password
     * 描述: 后端需要根据当前超级管理员的u_self_id和u_self_password来进行一次确权
     * */
    @CrossOrigin
    @DeleteMapping("v1/deleteRolePermission")
    public Result deleteRolePermission(
            @RequestBody MangeRequest mangeRequest
    ) {
        // 确权，判断是否具有修改全部用户信息的权限
        if (!authorizationService.isSuperManager(mangeRequest.getU_self_id(), mangeRequest.getU_self_password())) {
            return Result.failMSG("权限不足");
        }

        if (!authorizationService.isUserAvailable(mangeRequest.getU_self_id())) {
            return Result.failMSG("用户已被封禁");
        }

        // mangeRequest.getR_add_id()只可以为1,2
        if (mangeRequest.getR_add_id() != 1 && mangeRequest.getR_add_id() != 2) {
            return Result.failMSG("角色id不合法");
        }

        // manageRequest.getP_id() 只能为1,2,3
        if (mangeRequest.getP_add_id() != 1 && mangeRequest.getP_add_id() != 2 && mangeRequest.getP_add_id() != 3) {
            return Result.failMSG("将删除的权限id不合法");
        }

        RolePermission.RolePermissionId rolePermissionId = new RolePermission.RolePermissionId(mangeRequest.getR_add_id(), mangeRequest.getP_add_id());
        RolePermission newRolePermission = new RolePermission(rolePermissionId);

        if (!manageService.isRolePermissionExist(rolePermissionId)) {
            return Result.failMSG("角色权限不存在");
        }

        try {
            manageService.deleteRolePermission(newRolePermission);
        }
        catch (Exception e){
            return Result.failMSG("服务端故障,故障原因: " + e.getMessage());
        }

        return Result.success("删除成功");
    }

    /*
     * 接口: v1/test
     * 方法: GET
     * 参数: u_id,u_password
     * */
    @CrossOrigin
    @GetMapping("v1/finduserroleById")
    public boolean finduserroleById(
            @RequestParam("u_id") int u_id,
            @RequestParam("u_password") String u_password
    ) {
        return authorizationService.isAbleModifyAll(u_id,u_password);
    }

}
