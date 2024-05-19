package com.xjd.course.mvccourse.controller;


import com.xjd.course.mvccourse.controller.reponse.ArticleDetailResponse;
import com.xjd.course.mvccourse.controller.request.CreateArticleRequest;
import com.xjd.course.mvccourse.model.Article;
import com.xjd.course.mvccourse.service.ArticleService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

@RestController
public class ArticleController {

    @Resource
    ArticleService articleService;

    /**
     * 创建稿件
     * @param createArticleRequest 稿件内容
     * @return 稿件id
     */
    @PostMapping("/article")
    public Long createArticle(@RequestBody CreateArticleRequest createArticleRequest) {
        return articleService.createArticle(createArticleRequest.getTitle(), createArticleRequest.getContent());
    }

    /**
     * 获取稿件列表
     * @return 稿件列表
     */
    @GetMapping("/articles")
    public List<ArticleDetailResponse> getArticles() {
        List<Article> list = articleService.getAllArticles();
        List<ArticleDetailResponse> ret = new ArrayList<>();
        for(Article a : list) {
            ret.add(new ArticleDetailResponse(a.getId(), a.getTitle(), a.getContent(), a.getCreateTime(), a.getUpdateTime()));
        }
        return ret;
    }

    /**
     * 获取稿件
     * @param id 稿件id
     * @return 稿件
     */
    @GetMapping("/article")
    public ArticleDetailResponse getArticle(Long id) {
        Article article = articleService.getArticle(id);
        return new ArticleDetailResponse(article.getId(), article.getTitle(), article.getContent(), article.getCreateTime(), article.getUpdateTime());
    }

}
