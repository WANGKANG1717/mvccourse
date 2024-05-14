package com.xjd.course.mvccourse.service;

import com.xjd.course.mvccourse.exception.NotFindException;
import com.xjd.course.mvccourse.model.Article;
import com.xjd.course.mvccourse.repository.ArticleRepository;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class ArticleService {

    @Resource
    private ArticleRepository articleRepository;

    public Article findArticle(Long id) {
        return articleRepository.findById(id).orElseThrow(() -> new NotFindException());
    }
}
