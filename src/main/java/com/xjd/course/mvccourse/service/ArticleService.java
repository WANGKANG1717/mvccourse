package com.xjd.course.mvccourse.service;

import com.xjd.course.mvccourse.model.Article;
import com.xjd.course.mvccourse.repository.ArticleRepository;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class ArticleService {
    @Resource
    private ArticleRepository articleRepository;

    public List<Article> findArticles() {
        List<Article> articles = articleRepository.findAll();
        return articles;
    }
}
