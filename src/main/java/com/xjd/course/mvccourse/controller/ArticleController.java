package com.xjd.course.mvccourse.controller;

import com.xjd.course.mvccourse.controller.reponse.ArticleResponse;
import com.xjd.course.mvccourse.controller.request.CreateArticleRequest;
import com.xjd.course.mvccourse.model.Article;
import com.xjd.course.mvccourse.service.ArticleService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController
public class ArticleController {

    @Resource
    private ArticleService articleService;


    @PutMapping("/v1/articles")
    public void getArticle(@RequestBody CreateArticleRequest request) {
        Article article = articleService.findArticle(id);
    }

    @GetMapping("/v1/articles/{id}")
    public ArticleResponse getArticle(@PathVariable("id") Long id) {
        Article article = articleService.findArticle(id);
        return ArticleResponse.builder()
                .id(article.getId())
                .title(article.getTitle())
                .content(article.getContent())
                .createdTime(article.getCreatedTime())
                .updatedTime(article.getUpdatedTime()).build();
    }
}
