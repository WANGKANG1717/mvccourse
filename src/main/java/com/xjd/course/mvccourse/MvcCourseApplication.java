package com.xjd.course.mvccourse;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MvcCourseApplication {
//测试
    public static void test() {
        System.out.println("test");
    }

    public static void main(String[] args) {
        SpringApplication.run(MvcCourseApplication.class, args);
    }

}
