package com.xjd.course.mvc.repository;

import com.xjd.course.mvc.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ManageRepository extends JpaRepository<User, Integer> {

    @Query(nativeQuery = true,
            value = "SELECT `user`.*, " +
                    "GROUP_CONCAT(role.r_id ORDER BY role.r_id ASC SEPARATOR ', ') AS r_id, " +
                    "GROUP_CONCAT(role.r_name ORDER BY role.r_name ASC SEPARATOR ', ') AS r_name " +
                    "FROM `user` " +
                    "JOIN user_role on user_role.ur_u_id = `user`.u_id " +
                    "JOIN role on user_role.ur_r_id = role.r_id " +
                    "WHERE user_role.ur_r_id <> 3 " +
                    "GROUP BY user.u_id " +
                    "ORDER BY user.u_create_time DESC " +
                    "LIMIT :size " +
                    "OFFSET :pagenum" )
    List<Object[]> findUserRoleMange(@Param("pagenum") Integer pagenum, @Param("size") Integer size);

    @Query(nativeQuery = true,
            value = "SELECT `user`.*, " +
                    "GROUP_CONCAT(role.r_id ORDER BY role.r_id ASC SEPARATOR ', ') AS r_id, " +
                    "GROUP_CONCAT(role.r_name ORDER BY role.r_name ASC SEPARATOR ', ') AS r_name " +
                    "FROM `user` " +
                    "JOIN user_role on user_role.ur_u_id = `user`.u_id " +
                    "JOIN role on user_role.ur_r_id = role.r_id " +
                    "WHERE user_role.ur_r_id <> 3 " +
                    "GROUP BY user.u_id " +
                    "ORDER BY user.u_create_time DESC " )
    List<Object[]> findUserRoleMangeNum();
    /*
    * SELECT
		user.*,
		GROUP_CONCAT(role.r_id ORDER BY role.r_id ASC SEPARATOR ', ') AS r_id,
        GROUP_CONCAT(role.r_name ORDER BY role.r_name ASC SEPARATOR ', ') AS r_name
        FROM user
        JOIN user_role  ON user.u_id = user_role.ur_u_id
        JOIN role  ON user_role.ur_r_id = role.r_id
        GROUP BY user.u_id;
    * */
    @Query(nativeQuery = true,
            value = "SELECT `user`.*, " +
                    "GROUP_CONCAT(role.r_id ORDER BY role.r_id ASC SEPARATOR ', ') AS r_id, " +
                    "GROUP_CONCAT(role.r_name ORDER BY role.r_name ASC SEPARATOR ', ') AS r_name " +
                    "FROM `user` " +
                    "JOIN user_role on user_role.ur_u_id = `user`.u_id " +
                    "JOIN role on user_role.ur_r_id = role.r_id " +
                    "GROUP BY user.u_id "+
                    "ORDER BY user.u_create_time DESC " +
                    "LIMIT :size " +
                    "OFFSET :pagenum" )
    List<Object[]> findUserRoleSuperManage(@Param("pagenum") Integer pagenum, @Param("size") Integer size);

    @Query(nativeQuery = true,
            value = "SELECT `user`.*, " +
                    "GROUP_CONCAT(role.r_id ORDER BY role.r_id ASC SEPARATOR ', ') AS r_id, " +
                    "GROUP_CONCAT(role.r_name ORDER BY role.r_name ASC SEPARATOR ', ') AS r_name " +
                    "FROM `user` " +
                    "JOIN user_role on user_role.ur_u_id = `user`.u_id " +
                    "JOIN role on user_role.ur_r_id = role.r_id " +
                    "GROUP BY user.u_id " +
                    "ORDER BY user.u_create_time DESC " )
    List<Object[]> findUserRoleSuperMangeNum();

}
