package com.xjd.course.mvccourse.controller;

import com.xjd.course.mvccourse.common.Result;
import com.xjd.course.mvccourse.controller.request.CreateArticleRequest;
import com.xjd.course.mvccourse.model.T_article;
import com.xjd.course.mvccourse.service.ArticleService;
import com.xjd.course.mvccourse.service.TestService;
import com.xjd.course.mvccourse.service.TestServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.models.annotations.OpenAPI30;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/test")
public class FirstController {

    @GetMapping("/hello-world")
    public Map<String, Object> helloWorld() {
        return Map.of("message", "hello world !");
    }

    @Resource
    private TestService testService;

    @Resource
    private ArticleService articleService;


    @GetMapping("/test")
    public Result testJpa(){
        List<String> result = testService.getTestData();
        return Result.success("成功",result);
    }


    @Operation(tags = "新建一个稿件")
    @PostMapping("/createArticle")
    public Result createArticle(@RequestBody CreateArticleRequest createArticleRequest){
        articleService.createArticle(createArticleRequest);
        return Result.success("成功");
    }

    @Operation(tags = "获取全部稿件详情")
    @GetMapping("/getAllArticle")
    public Result getAllArticle(){
        List<T_article> list = articleService.getAllArticle();
        return Result.success("成功",list);
    }

    @Operation(tags = "获取单个稿件详情")
    @GetMapping("/getArticleById")
    public Result getArticleById(@Schema(description = "稿件的主键") @RequestParam("id") String id){
        Optional<T_article> tArticle = articleService.getArticleById(id);
        return Result.success("成功",tArticle);
    }


}
