package com.xjd.course.mvccourse.model;

import lombok.Data;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;
import java.sql.Date;
import java.sql.Timestamp;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "t_article")
@EntityListeners(AuditingEntityListener.class)
public class T_article {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "title")
    private String title;

    @Column(name = "content")
    private String content;

    @CreatedDate
    @Column(name = "created_time")
    private LocalDateTime created_time;

    @LastModifiedDate
    @Column(name = "updated_time")
    private LocalDateTime updated_time;

    public T_article() {
        super();
    }


    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }


    public T_article(String title, String content) {
        this.title = title;
        this.content = content;
    }
}
