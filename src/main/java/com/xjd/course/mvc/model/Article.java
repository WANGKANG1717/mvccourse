/*
* Author: chenbangxin
* Date: 2024/05/17
* function: Article实体类
* */
package com.xjd.course.mvc.model;

import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "article")
@EntityListeners(AuditingEntityListener.class)
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Article {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int a_id;

    private String a_title;

    private String a_content;

    private String a_image;

    private int a_author;

    @CreatedDate
    @Column(updatable = false)  //需要加这个注解因为只有在创建的时候才会更新这个字段
    LocalDateTime a_created_time;

    @LastModifiedDate
    LocalDateTime a_updated_time;

}
