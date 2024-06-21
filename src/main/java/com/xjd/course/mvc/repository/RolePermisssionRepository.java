package com.xjd.course.mvc.repository;

import com.xjd.course.mvc.model.RolePermission;
import com.xjd.course.mvc.model.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RolePermisssionRepository  extends JpaRepository<RolePermission,RolePermission.RolePermissionId> {



}
