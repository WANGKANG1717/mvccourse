package com.xjd.course.mvc.service.common;

import com.xjd.course.mvc.model.PureUser;
import com.xjd.course.mvc.repository.AuthorizationRepository;
import com.xjd.course.mvc.repository.SimpleManageRepository;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class AuthorizationService {

    @Resource
    private AuthorizationRepository authorizationRepository;

    @Resource
    private SimpleManageRepository simpleManageRepository;

    /*
     * 参数:用户id,用户密码
     * 输出:是否具有权限1，普通业务权限
     * 功能:判断用户是否具有权限1，且进行确权
     * */
    public boolean isAbleSimple(int u_id, String u_password) {
        if (authorizationRepository.isAbleSimple(u_id, u_password) >= 1) {
            return true;
        } else {
            return false;
        }
    }

    /*
     * 参数:用户id,用户密码
     * 输出:是否具有权限2，修改自己信息的权限
     * 功能:判断用户是否具有权限2，且进行确权
     * */
    public boolean isAbleModifySelf(int u_id, String u_password) {
        if (authorizationRepository.isAbleModifySelf(u_id, u_password) >= 1) {
            return true;
        } else {
            return false;
        }
    }


    /*
     * 参数:用户id,用户密码
     * 输出:是否具有权限3，修改所有用户的权限
     * 功能:判断用户是否具有权限3，且进行确权
     * */
    public boolean isAbleModifyAll(int u_id, String u_password) {
        if (authorizationRepository.isUserAbleModifyAll(u_id, u_password) >= 1) {
            return true;
        } else {
            return false;
        }
    }

    /*
     * 参数:用户id,用户密码
     * 输出:是否具有权限1，普通业务权限
     * 功能:判断用户是否具有权限1，且进行确权
     * */
    public boolean isAbleSimpleById(int u_id) {
        if (authorizationRepository.isAbleSimpleById(u_id) >= 1) {
            return true;
        } else {
            return false;
        }
    }

    /*
     * 参数:用户id,用户密码
     * 输出:是否具有权限2，修改自己信息的权限
     * 功能:判断用户是否具有权限2，且进行确权
     * */
    public boolean isAbleModifySelfById(int u_id) {
        if (authorizationRepository.isAbleModifySelfById(u_id) >= 1) {
            return true;
        } else {
            return false;
        }
    }


    /*
     * 参数:用户id,用户密码
     * 输出:是否具有权限3，修改所有用户的权限
     * 功能:判断用户是否具有权限3，且进行确权
     * */
    public boolean isAbleModifyAllById(int u_id) {
        if (authorizationRepository.isAbleModifyAllById(u_id) >= 1) {
            return true;
        } else {
            return false;
        }
    }


    /*
     * 参数:int u_id
     * 返回：boolean
     * 功能:判断用户是否可用，即用户状态为0则可用,用户状态为1则是封禁
     * */
    public boolean isUserAvailable(int u_id) {
        PureUser user = simpleManageRepository.findById(u_id).get();
        return user.getU_status() == 0;
    }


    /*
     * 参数:用户id,用户密码
     * 输出:是否是超级管理员
     * 功能:判断当前用户是否是具有超级管理员权限，且进行确权
     * */
    public boolean isSuperManager(int u_id, String u_password) {
        if (authorizationRepository.isUserSuperManager(u_id, u_password) >= 1) {
            return true;
        } else {
            return false;
        }
    }

    /*
     * 参数:用户id
     * 输出:是否是超级管理员
     * 功能:判断用户是否是具有超级管理员权限
     * */
    public boolean isSuperManagerById(int u_id) {
        if (authorizationRepository.isSuperManagerById(u_id) >= 1) {
            return true;
        } else {
            return false;
        }
    }


    /*
     * 参数:用户id,用户密码
     * 输出:是否是普通管理员
     * 功能:判断用户是否是管理员权限，且进行确权
     * */
    public boolean isSimpleManager(int u_id, String u_password) {
        if (authorizationRepository.isUserSimpleManager(u_id, u_password) >= 1) {
            return true;
        } else {
            return false;
        }
    }

    /*
     * 参数:用户id,用户密码
     * 输出:是否是普通用户
     * 功能:判断用户是否是管理员权限，且进行确权
     * */
    public boolean isSimpleUserById(int u_id) {
        if (authorizationRepository.isSimpleUserManagerById(u_id) >= 1) {
            return true;
        } else {
            return false;
        }
    }

    /*
     * 参数:用户id
     * 输出:是否是普通管理员
     * 功能:判断用户是否普通理员
     * */
    public boolean isSimpleManagerById(int u_id) {
        if (authorizationRepository.isSimpleManagerById(u_id) >= 1) {
            return true;
        } else {
            return false;
        }
    }

    /*
     * 参数:用户id,用户密码
     * 输出:密码和ID匹配：1，反之0
     * 功能:判断密码是否正确
     * */
    public boolean isUserIdMatchPassword(int u_id, String u_password) {
        if (authorizationRepository.isUserIdMatchPassword(u_id, u_password) >= 1) {
            return true;
        } else {
            return false;
        }
    }

    /*
     * 参数:用户id
     * 输出:ID存在:1,不存在:0
     * 功能:判断ID是否存在
     * */
    public boolean isUserIdExist(int u_id) {
        if (authorizationRepository.isUserIdExist(u_id) >= 1) {
            return true;
        } else {
            return false;
        }
    }

    public List<PureUser> findtest(String u_password) {

        return authorizationRepository.findtest(u_password);
    }

}
