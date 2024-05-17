package com.xjd.course.mvccourse.controller;

import com.xjd.course.mvccourse.common.Result;
import com.xjd.course.mvccourse.service.TestService;
import com.xjd.course.mvccourse.service.TestServiceImpl;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/test")
public class FirstController {

    @GetMapping("/hello-world")
    public Map<String, Object> helloWorld() {
        return Map.of("message", "hello world !");
    }

    @Resource
    private TestService testService;


    @GetMapping("/test")
    public Result testJpa(){
        List<String> result = testService.getTestData();
        return Result.success("成功",result);
    }
}
