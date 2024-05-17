package com.xjd.course.mvccourse.service;

import com.xjd.course.mvccourse.controller.request.CreateArticleRequest;
import com.xjd.course.mvccourse.model.T_article;
import com.xjd.course.mvccourse.repository.ArticleRepository;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class ArticleServiceImpl implements ArticleService{

    @Resource
    private ArticleRepository articleRepository;


    @Override
    public void createArticle(CreateArticleRequest createArticleRequest) {
        T_article tArticle = new T_article(createArticleRequest.getTitle(),createArticleRequest.getContent());
        articleRepository.save(tArticle);
    }
}
