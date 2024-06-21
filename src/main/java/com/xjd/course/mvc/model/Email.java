package com.xjd.course.mvc.model;


import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "email")
@EntityListeners(AuditingEntityListener.class)
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Email {
    @Id
    private int e_id;

    private String e_email;

    private String e_verify_code;

    @CreatedDate
    @Column(updatable = false)  //需要加这个注解因为只有在创建的时候才会更新这个字段
    LocalDateTime e_create_time;

    LocalDateTime e_modify_time;

    private int e_status;
}
