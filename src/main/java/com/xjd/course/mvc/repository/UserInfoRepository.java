package com.xjd.course.mvc.repository;

import com.xjd.course.mvc.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserInfoRepository extends JpaRepository<User, Integer> {
    @Query(nativeQuery = true,
            value = "SELECT `user`.u_id, `user`.u_name, `user`.u_email, `user`.u_about, `user`.u_avatar, " +
                    "`user`.u_coin, `user`.u_exp, role.r_id, role.r_name, `user`.u_status " +
                    "FROM `user` " +
                    "JOIN user_role on user_role.ur_u_id = `user`.u_id " +
                    "JOIN role on user_role.ur_r_id = role.r_id " +
                    "WHERE `user`.u_id = :u_id " +
                    "AND `user`.u_password = :u_password " +
                    "GROUP BY `user`.u_id, role.r_id, role.r_name")
    List<Object[]> findUserInfo(@Param("u_id") int u_id, @Param("u_password") String u_password);

}
