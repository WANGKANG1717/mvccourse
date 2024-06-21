package com.xjd.course.mvccourse.model;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import lombok.*;
import javax.persistence.*;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name="t_article")
public class Article {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name="title")
    private String title;

    @Column(name="content")
    private String content;

    @Column(name="image")
    private byte[] image;

    @Column(name="image_suffix")
    private String imageSuffix;

    @CreatedDate
    @Column(name="create_time", updatable = false)
    private LocalDateTime createTime;

    @LastModifiedDate
    @Column(name="update_time")
    private LocalDateTime updateTime;
}
