package com.xjd.course.mvccourse.controller;

import com.xjd.course.mvccourse.controller.reponse.ArticleDetailResponse;
import com.xjd.course.mvccourse.controller.request.CreateArticleRequest;
import com.xjd.course.mvccourse.model.Article;
import com.xjd.course.mvccourse.service.ArticleService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@RestController
public class ArticleController {

    @Resource
    ArticleService articleService;

    /*
    * 接口: v1/articles
    * 方法: GET
    * 描述: 获取所有文章
    * */
    @GetMapping("v1/articles")
    List<ArticleDetailResponse> articles() {
        List<Article> articles = articleService.findArticles();

//        java lambada 表达式 函数式编程
        List<ArticleDetailResponse> responseList = articles.stream()
                .map(article -> {
                    return ArticleDetailResponse.builder()
                            .id(article.getId())
                            .title(article.getTitle())
                            .content(article.getContent())
                            .createdTime(article.getCreatedTime())
                            .updatedTime(article.getUpdatedTime())
                            .build();
                }).collect(Collectors.toList()
                );

        return responseList;
    }

    /*
    * 接口: v1/addArticle
    * 方法: POST
    * 描述: 新增文章
    * 参数: title, content
    * */
    @PostMapping("v1/addArticle")
    public Article addArticle(@RequestBody CreateArticleRequest articleRequest) {
        return articleService.addArticle(articleRequest.getTitle(), articleRequest.getContent());
    }


}
