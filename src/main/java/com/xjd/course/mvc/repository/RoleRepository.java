package com.xjd.course.mvc.repository;

import com.xjd.course.mvc.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoleRepository extends JpaRepository<Role, Integer> {

    @Query(nativeQuery = true,
            value = "select role.*,permission.*" +
                    "FROM role " +
                    "JOIN role_permission ON role_permission.rp_r_id = role.r_id " +
                    "JOIN permission ON role_permission.rp_p_id = permission.p_id " +
                    "ORDER BY role.r_id ASC" )
    List<Object[]> getRolePermission();
}
