package com.xjd.course.mvc.repository;

import com.xjd.course.mvc.model.PureUser;
import com.xjd.course.mvc.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
//
//@Repository
//public interface AuthorizationRepository extends JpaRepository<User, Integer>{
//
////    @Query(nativeQuery = true,
////            value = "SELECT COUNT(*) AS count_result " +
////                    "FROM user " +
////                    "INNER JOIN user_role ON user.u_id = user_role.ur_u_id " +
////                    "WHERE user.u_id = :u_id " +
////                    "AND user.u_password = :u_password " +
////


@Repository
public interface AuthorizationRepository extends JpaRepository<PureUser, Integer> {

    @Query(nativeQuery = true,
            value = "SELECT COUNT(*) AS count_result " +
                    "FROM user " +
                    "WHERE user.u_id = :u_id")
    int isUserIdExist(@Param("u_id") int u_id);

    @Query(nativeQuery = true,
            value = "SELECT COUNT(*) AS count_result " +
                    "FROM user " +
                    "WHERE user.u_id = :u_id " +
                    "AND user.u_password = :u_password")
    int isUserIdMatchPassword(@Param("u_id") int u_id, @Param("u_password") String u_password);


    @Query(nativeQuery = true,
            value = "SELECT COUNT(*) AS count_result " +
                    "FROM user " +
                    "INNER JOIN user_role ON user.u_id = user_role.ur_u_id " +
                    "WHERE user.u_id = :u_id " +
                    "AND user.u_password = :u_password "+
                    "AND user_role.ur_r_id = 3" )
    int isUserSuperManager(@Param("u_id") int u_id, @Param("u_password") String u_password);

    @Query(nativeQuery = true,
            value = "SELECT COUNT(*) AS count_result " +
                    "FROM user " +
                    "INNER JOIN user_role ON user.u_id = user_role.ur_u_id " +
                    "WHERE user.u_id = :u_id " +
                    "AND user.u_password = :u_password "+
                    "AND user_role.ur_r_id = 2" )
    int isUserSimpleManager(@Param("u_id") int u_id, @Param("u_password") String u_password);



    @Query(nativeQuery = true,
            value = "SELECT COUNT(*) AS count_result " +
                    "FROM user " +
                    "JOIN user_role ON user.u_id = user_role.ur_u_id " +
                    "JOIN role ON user_role.ur_r_id = role.r_id " +
                    "JOIN role_permission ON role_permission.rp_r_id = role.r_id " +
                    "JOIN permission ON role_permission.rp_p_id = permission.p_id " +
                    "WHERE user.u_id = :u_id " +
                    "AND user.u_password = :u_password " +
                    "AND permission.p_id = 1" )
    int isAbleSimple(@Param("u_id") int u_id, @Param("u_password") String u_password);

    @Query(nativeQuery = true,
            value = "SELECT COUNT(*) AS count_result " +
                    "FROM user " +
                    "JOIN user_role ON user.u_id = user_role.ur_u_id " +
                    "JOIN role ON user_role.ur_r_id = role.r_id " +
                    "JOIN role_permission ON role_permission.rp_r_id = role.r_id " +
                    "JOIN permission ON role_permission.rp_p_id = permission.p_id " +
                    "WHERE user.u_id = :u_id " +
                    "AND user.u_password = :u_password " +
                    "AND permission.p_id = 2" )
    int isAbleModifySelf(@Param("u_id") int u_id, @Param("u_password") String u_password);

    @Query(nativeQuery = true,
            value = "SELECT COUNT(*) AS count_result " +
                    "FROM user " +
                    "JOIN user_role ON user.u_id = user_role.ur_u_id " +
                    "JOIN role ON user_role.ur_r_id = role.r_id " +
                    "JOIN role_permission ON role_permission.rp_r_id = role.r_id " +
                    "JOIN permission ON role_permission.rp_p_id = permission.p_id " +
                    "WHERE user.u_id = :u_id " +
                    "AND user.u_password = :u_password " +
                    "AND permission.p_id = 3" )
    int isUserAbleModifyAll(@Param("u_id") int u_id, @Param("u_password") String u_password);

    @Query(nativeQuery = true,
            value = "SELECT COUNT(*) AS count_result " +
                    "FROM user " +
                    "JOIN user_role ON user.u_id = user_role.ur_u_id " +
                    "JOIN role ON user_role.ur_r_id = role.r_id " +
                    "WHERE user.u_id = :u_id " +
                    "AND role.r_id = 3 " )
    int isSuperManagerById(@Param("u_id") int u_id);

    @Query(nativeQuery = true,
            value = "SELECT COUNT(*) AS count_result " +
                    "FROM user " +
                    "JOIN user_role ON user.u_id = user_role.ur_u_id " +
                    "JOIN role ON user_role.ur_r_id = role.r_id " +
                    "WHERE user.u_id = :u_id " +
                    "AND role.r_id = 2 " )
    int isSimpleManagerById(@Param("u_id") int u_id);

    @Query(nativeQuery = true,
            value = "SELECT COUNT(*) AS count_result " +
                    "FROM user " +
                    "JOIN user_role ON user.u_id = user_role.ur_u_id " +
                    "JOIN role ON user_role.ur_r_id = role.r_id " +
                    "WHERE user.u_id = :u_id " +
                    "AND role.r_id = 1 " )
    int isSimpleUserManagerById(@Param("u_id") int uId);

    @Query(nativeQuery = true,
            value = "SELECT * " +
                  "FROM user " +
              "INNER JOIN user_role ON user.u_id = user_role.ur_u_id "+
                   "WHERE user.u_password=?1")
//                  "AND user_role.ur_r_id = 3")
    List<PureUser> findtest(String u_password);

    @Query(nativeQuery = true,
            value = "SELECT COUNT(*) AS count_result " +
                    "FROM user " +
                    "JOIN user_role ON user.u_id = user_role.ur_u_id " +
                    "JOIN role ON user_role.ur_r_id = role.r_id " +
                    "JOIN role_permission ON role_permission.rp_r_id = role.r_id " +
                    "JOIN permission ON role_permission.rp_p_id = permission.p_id " +
                    "WHERE user.u_id = :u_id " +
                    "AND permission.p_id = 1" )
    int isAbleSimpleById(@Param("u_id") int uId);

    @Query(nativeQuery = true,
            value = "SELECT COUNT(*) AS count_result " +
                    "FROM user " +
                    "JOIN user_role ON user.u_id = user_role.ur_u_id " +
                    "JOIN role ON user_role.ur_r_id = role.r_id " +
                    "JOIN role_permission ON role_permission.rp_r_id = role.r_id " +
                    "JOIN permission ON role_permission.rp_p_id = permission.p_id " +
                    "WHERE user.u_id = :u_id " +
                    "AND permission.p_id = 2" )
    int isAbleModifySelfById(@Param("u_id") int uId);

    @Query(nativeQuery = true,
            value = "SELECT COUNT(*) AS count_result " +
                    "FROM user " +
                    "JOIN user_role ON user.u_id = user_role.ur_u_id " +
                    "JOIN role ON user_role.ur_r_id = role.r_id " +
                    "JOIN role_permission ON role_permission.rp_r_id = role.r_id " +
                    "JOIN permission ON role_permission.rp_p_id = permission.p_id " +
                    "WHERE user.u_id = :u_id " +
                    "AND permission.p_id = 3" )
    int isAbleModifyAllById(@Param("u_id") int uId);
}
