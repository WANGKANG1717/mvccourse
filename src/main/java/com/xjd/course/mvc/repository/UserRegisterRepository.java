package com.xjd.course.mvc.repository;

import com.xjd.course.mvc.model.PureUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.Optional;

@Repository
public interface UserRegisterRepository extends JpaRepository<PureUser, Long> {
    @Query(nativeQuery = true,
            value = "SELECT u_id FROM user u WHERE u.u_name = :uName")
    Integer findByUName(@Param("uName") String uName);

    @Query(nativeQuery = true,
            value = "SELECT u_id FROM user u WHERE u.u_email = :uEmail")
    Integer findByUEmail(@Param("uEmail") String uEmail);

    @Query(nativeQuery = true,
            value = "SELECT MAX(u_id) FROM user")
    Integer findMaxId();

    @Query(nativeQuery = true,
            value = "SELECT * FROM user u WHERE u.u_email = :uEmail")
    Optional<PureUser> findByUemail(@Param("uEmail") String uEmail);
}