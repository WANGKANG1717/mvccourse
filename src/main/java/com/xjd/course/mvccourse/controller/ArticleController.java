package com.xjd.course.mvccourse.controller;

import com.xjd.course.mvccourse.controller.reponse.ArticleDetailResponse;
import com.xjd.course.mvccourse.controller.request.CreateArticleRequest;
import com.xjd.course.mvccourse.model.Article;
import com.xjd.course.mvccourse.service.ArticleService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

@RestController
public class ArticleController {

    @Resource
    private ArticleService articleService;


    @PostMapping("/v1/articles")
    public void getArticle(@RequestBody @Valid CreateArticleRequest request) {
        Article article = Article.builder()
                .title(request.getTitle())
                .content(request.getContent()).build();
        articleService.create(article);
    }

    @GetMapping("/v1/articles")
    public List<ArticleDetailResponse> getArticles() {
        List<Article> articles = articleService.findAll();
        return articles.stream()
                .map(article -> ArticleDetailResponse.builder()
                        .id(article.getId())
                        .title(article.getTitle())
                        .content(article.getContent())
                        .createdTime(article.getCreatedTime())
                        .updatedTime(article.getUpdatedTime()).build())
                .collect(Collectors.toList());
    }

    @GetMapping("/v1/articles/{id}")
    public ArticleDetailResponse getArticle(@PathVariable("id") Long id) {
        Article article = articleService.findById(id);
        return ArticleDetailResponse.builder()
                .id(article.getId())
                .title(article.getTitle())
                .content(article.getContent())
                .createdTime(article.getCreatedTime())
                .updatedTime(article.getUpdatedTime()).build();
    }
}
