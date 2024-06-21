package com.xjd.course.mvc.repository;

import com.xjd.course.mvc.model.PureUser;
import com.xjd.course.mvc.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SimpleManageRepository extends JpaRepository<PureUser, Integer> {
}
