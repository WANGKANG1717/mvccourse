package com.xjd.course.mvccourse.service;

import com.xjd.course.mvccourse.model.Article;
import com.xjd.course.mvccourse.repository.ArticleRepository;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ArticleService {
    @Resource
    private ArticleRepository articleRepository;
    public List<Article> findArticles(){
        List<Article> articles=articleRepository.findAll();
        return articles;
    }

    public Article createArticle(String title, String content) {
        Article article = Article.builder()
                .title(title)
                .content(content)
                .build();
        // Manually set the createdTime and updatedTime
        article.setCreatedTime(LocalDateTime.now());
        article.setUpdatedTime(LocalDateTime.now());
        articleRepository.save(article);
        return article;
    }
}


