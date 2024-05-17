package com.xjd.course.mvccourse.service;

import com.xjd.course.mvccourse.controller.request.CreateArticleRequest;

public interface ArticleService {
    void createArticle(CreateArticleRequest createArticleRequest);
}
