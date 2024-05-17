package com.xjd.course.mvccourse.service;

import com.xjd.course.mvccourse.controller.request.CreateArticleRequest;
import com.xjd.course.mvccourse.model.T_article;

import java.util.List;
import java.util.Optional;

public interface ArticleService {
    void createArticle(CreateArticleRequest createArticleRequest);

    List<T_article> getAllArticle();

    Optional<T_article> getArticleById(String id);
}
