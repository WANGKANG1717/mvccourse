package com.xjd.course.mvc.model;


import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "user")
@EntityListeners(AuditingEntityListener.class)
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int u_id;

    private String u_name;

    private String u_password;

    private String u_email;

    private String u_about;

    private int u_exp;

    private int u_coin;

    private String u_avatar;

    private int r_id;

    private String r_name;

    @CreatedDate
    @Column(updatable = false)  //需要加这个注解因为只有在创建的时候才会更新这个字段
    LocalDateTime u_createTime;

    private int u_status;

    public Object getuStatus() {
        return null;
    }

    public Object getuPassword() {
        return null;
    }

    public String getRole() {
        return null;
    }
}
