package com.xjd.course.mvccourse.service;

import com.xjd.course.mvccourse.exception.NotFindException;
import com.xjd.course.mvccourse.model.Article;
import com.xjd.course.mvccourse.repository.ArticleRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class ArticleService {

    @Resource
    private ArticleRepository articleRepository;


    public void create(Article article) {
        articleRepository.save(article);
    }

    public Article findById(Long id) {
        return articleRepository.findById(id).orElseThrow(() -> new NotFindException());
    }

    public List<Article> findAll() {
        return articleRepository.findAll(Sort.by(Sort.Direction.DESC, "createdDate"));
    }
}
