package com.xjd.course.mvccourse.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FirstController {

    @GetMapping("/hello-world")
    public String helloWorld(String name) {
        return "hello world :" + name;
    }
}
