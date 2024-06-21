
package com.xjd.course.mvc.repository;

import com.xjd.course.mvc.model.Email;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.time.LocalDateTime;

@Repository
public interface EmailSendRepository extends JpaRepository<Email, Long> {
    @Query(nativeQuery = true,
            value = "SELECT e_modify_time FROM email WHERE e_email = :eEmail")
    LocalDateTime findDateByUEmail(@Param("eEmail") String eEmail);

    @Modifying
    @Transactional
    @Query("UPDATE Email e SET e.e_verify_code = :code WHERE e.e_verify_code = :email")
    int updateVerifyCodeByEmail(String email, String code);

    @Query(nativeQuery = true,
            value = "SELECT MAX(email.e_id) FROM email")
    Integer findMaxId();

    @Query(nativeQuery = true,
            value = "SELECT COUNT(*) FROM email WHERE e_email = :email AND e_verify_code = :code")
    long existsByEEmailAndECode(@Param("email") String email, @Param("code") String code);
}