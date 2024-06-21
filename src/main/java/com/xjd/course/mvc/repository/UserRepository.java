package com.xjd.course.mvc.repository;

import com.xjd.course.mvc.model.PureUser;
import com.xjd.course.mvc.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface UserRepository extends JpaRepository<PureUser, Integer> {

    @Query(nativeQuery = true,
            value = "select * " +
                    "FROM user " +
                    "WHERE user.u_name = :u_name " +
                    "AND user.u_password = :u_password "
    )
    PureUser findByUName(@Param("u_name") String u_name, @Param("u_password") String u_password);


    @Query(nativeQuery = true,
            value = "SELECT " +
                    "GROUP_CONCAT(role.r_id ORDER BY role.r_id ASC SEPARATOR ', ') AS r_id " +
                    "FROM `user` " +
                    "JOIN user_role on user_role.ur_u_id = `user`.u_id " +
                    "JOIN role on user_role.ur_r_id = role.r_id " +
                    "WHERE user.u_id = :u_id " +
                    "GROUP BY user.u_id "
    )
    String getRole(@Param("u_id") int u_id);

    @Query(nativeQuery = true,
            value = "SELECT u_name FROM `user` WHERE user.u_id = :u_id "
    )
    String getName(@Param("u_id") int u_id);

    @Query(nativeQuery = true,
            value = "SELECT u_avatar FROM `user` WHERE user.u_id = :u_id "
    )
    String getAvatar(@Param("u_id") int u_id);
}
