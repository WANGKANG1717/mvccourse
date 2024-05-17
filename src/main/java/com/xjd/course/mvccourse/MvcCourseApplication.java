package com.xjd.course.mvccourse;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class MvcCourseApplication {
//测试
    public static void test() {
        System.out.println("test");
    }

    public static void main(String[] args) {
//        Springboot程序入口
        SpringApplication.run(MvcCourseApplication.class, args);
    }

}
