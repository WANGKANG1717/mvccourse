package com.xjd.course.mvc.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import javax.persistence.Column;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@Getter
@Setter
public class ArticleDto {

    private int a_id;

    private String a_title;

    private String a_content;

    private String a_image;

    private int a_author;

    private String a_author_name;

    private String a_author_avatar;

    LocalDateTime a_created_time;

    LocalDateTime a_updated_time;
}
