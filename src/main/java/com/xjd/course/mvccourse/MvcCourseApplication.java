package com.xjd.course.mvccourse;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
//@EnableAutoConfiguration
@EnableJpaRepositories
public class MvcCourseApplication {

    public static void main(String[] args) {
        SpringApplication.run(MvcCourseApplication.class, args);
//        System.out.println("1");
    }
}