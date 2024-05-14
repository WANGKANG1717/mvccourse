package com.xjd.course.mvccourse;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class MvcCourseApplication {

    public static void main(String[] args) {
        SpringApplication.run(MvcCourseApplication.class, args);
    }

}
