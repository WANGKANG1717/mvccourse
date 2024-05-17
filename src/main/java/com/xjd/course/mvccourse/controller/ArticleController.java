package com.xjd.course.mvccourse.controller;

import com.xjd.course.mvccourse.controller.reponse.ArticleDetailResponse;
import com.xjd.course.mvccourse.model.Article;
import com.xjd.course.mvccourse.repository.ArticleRepository;
import com.xjd.course.mvccourse.service.ArticleService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RestController
public class ArticleController {
    @Resource
    private ArticleService articleService;
    @GetMapping("/v1/articles")
    List<ArticleDetailResponse> articles() {
        List<Article> articles = articleService.findAll();
        List<ArticleDetailResponse> responseList = articles.stream().map(article -> {
            return ArticleDetailResponse.builder()
                    .id(article.getId())
                    .title(article.getTitle())
                    .content(article.getContent())
                    .createdTime(LocalDateTime.parse(article.getCreatedTime()))
                    .build();
        }).collect(Collectors.toList());
        return responseList;
    }
}
