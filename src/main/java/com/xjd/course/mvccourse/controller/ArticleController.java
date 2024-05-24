package com.xjd.course.mvccourse.controller;

import com.xjd.course.mvccourse.controller.reponse.ArticleDetailResponse;
import com.xjd.course.mvccourse.controller.request.CreateArticleRequest;
import com.xjd.course.mvccourse.model.Article;
import com.xjd.course.mvccourse.service.ArticleService;
import org.springframework.web.bind.annotation.*;


import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@RestController
public class ArticleController {

    @Resource
    ArticleService articleService;

    /*
    * 接口: v1/articles
    * 方法: GET
    * 参数: 无
    * 描述: 获取所有文章
    * */
    @CrossOrigin
    @GetMapping("v1/articles")
    List<ArticleDetailResponse> articles() {
        List<Article> articles = articleService.findArticles();

//        java lambada 表达式 函数式编程
        List<ArticleDetailResponse> responseList = articles.stream()
                .map(article -> {
                    return ArticleDetailResponse.builder()
                            .id(article.getId())
                            .title(article.getTitle())
                            .content(article.getContent())
                            .createdTime(article.getCreatedTime())
                            .updatedTime(article.getUpdatedTime())
                            .build();
                }).collect(Collectors.toList()
                );

        return responseList;
    }

    /*
    * 接口: v1/addArticle
    * 方法: POST
    * 参数: title, content
    * 功能: 新增文章
    * */
    @CrossOrigin
    @PostMapping("v1/addArticle")
    public Article addArticle(@RequestBody CreateArticleRequest articleRequest) {
        return articleService.addArticle(articleRequest.getTitle(), articleRequest.getContent(),articleRequest.getImage());
    }

    /*
    * 接口: v1/deleteArticle
    * 方法: DELETE
    * 参数: id
    * 描述: 删除文章
    * */
    @CrossOrigin
    @DeleteMapping("v1/deleteArticle")
    public void deleteArticle(@RequestBody CreateArticleRequest articleRequest) {
        articleService.deleteArticle(articleRequest.getId());
    }

    /*
    * 接口: v1/updateArticle
    * 方法: PUT
    * 参数: id, title, content
    * 功能: 更新指定id的文章的标题和内容
    * */
    @PutMapping("v1/updateArticle")
    public void updateArticle(@RequestBody CreateArticleRequest articleRequest) {
        articleService.updateArticle(articleRequest.getId(), articleRequest.getTitle(), articleRequest.getContent());
    }

    /*
    * 接口: v1/searchArticles
    * 方法: GET
    * 参数: 文章标题关键字title_search
    * 描述: 根据标题关键字查询可能匹配的文章
    * */
    @GetMapping("v1/searchArticles")
    public List<Article> searchArticles(@RequestBody CreateArticleRequest articleRequest) {
        return articleService.findByTitle(articleRequest.getTiltle_search());
    }

    /*
    * 接口: v1/searchArticlesById
    * 方法: GET
    * 参数: 文章id
    * 描述: 根据id查询文章
    * */
//   现在调试时遇到了跨域问题，加一个忽略跨域的注解
    @CrossOrigin
    @GetMapping("v1/searchArticlesById")
    public Article searchArticlesById( @RequestParam("id") long id) {
        return articleService.findById(id);
    }

    /*
    * 接口: v1/articlesPaged
    * 方法: GET
    * 参数: 当前页数page,每页显示的文章数size
    * 描述: 按照更新时间排序文章，且进行了分页处理
    * */
    @CrossOrigin
    @GetMapping("v1/articlesOrderByUpdatedTimePaged")
    public List<ArticleDetailResponse> articlesPaged(
            @RequestParam("page") int page,
            @RequestParam("size") int size
    ) {
        return articleService.findArticlesOrderByUpdatedTimePaged(page,size).stream()
                .map(article -> {  //将 ArticlePaged流 对象映射为 ArticleDetailResponse 对象
                    return ArticleDetailResponse.builder() //创建一个 ArticleDetailResponse 对象
                            .id(article.getId())
                            .title(article.getTitle())
                            .content(article.getContent())
                            .createdTime(article.getCreatedTime())
                            .updatedTime(article.getUpdatedTime())
                            .build(); //结束 对 ArticleDetailResponse 对象的构建
                }).collect(Collectors.toList()); //将映射后的 ArticleDetailResponse 对象收集到一个列表中
    }



}
