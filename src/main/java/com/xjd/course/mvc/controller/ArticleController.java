package com.xjd.course.mvc.controller;

import com.xjd.course.mvc.common.Result;
import com.xjd.course.mvc.controller.reponse.ArticleDetailResponse;
import com.xjd.course.mvc.controller.reponse.PagedArticlesResponse;
import com.xjd.course.mvc.controller.request.CreateArticleRequest;
import com.xjd.course.mvc.model.Article;
import com.xjd.course.mvc.service.ArticleService;
import com.xjd.course.mvc.service.UserService;
import com.xjd.course.mvc.service.common.AuthorizationService;
import org.springframework.web.bind.annotation.*;


import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

@RestController
public class ArticleController {

    @Resource
    ArticleService articleService;

    @Resource
    AuthorizationService authorizationService;

    @Resource
    UserService userService;

    /*
    * 接口: v1/articles
    * 方法: GET
    * 参数: u_id, u_password验权
    * 描述: 获取所有文章
    * */
    @CrossOrigin
    @GetMapping("v1/articles")
    public Result articles(
            @RequestParam("u_id") int u_id,
            @RequestParam("u_password") String u_password
    ) {


        if (!authorizationService.isAbleSimple(u_id, u_password)) {
            return Result.failMSG("没有权限");
        }

        List<Article> articles = articleService.findArticles();

//        java lambada 表达式 函数式编程
        List<ArticleDetailResponse> responseList = articles.stream()
                .map(article -> {
                    return ArticleDetailResponse.builder()
                            .id(article.getA_id())
                            .title(article.getA_title())
                            .content(article.getA_content())
                            .image(article.getA_image())
                            .author_id(article.getA_author())
                            .createdTime(article.getA_created_time())
                            .updatedTime(article.getA_updated_time())
                            .build();
                }).collect(Collectors.toList()
                );

        return Result.success(responseList);

    }

    /*
    * 接口: v1/addArticle
    * 方法: POST
    * 参数: title, content,image, author_id, u_self_id,u_self_password
    * 功能: 新增文章
    * */
    @CrossOrigin
    @PostMapping("v1/addArticle")
    public Result addArticle(@RequestBody CreateArticleRequest articleRequest) {
        if (!authorizationService.isAbleSimple(articleRequest.getU_self_id(), articleRequest.getU_self_password()))
        {
            return Result.failMSG("没有权限");
        }

        if(articleRequest.getAuthor_id() != articleRequest.getU_self_id()){
            return Result.failMSG("只能添加自己的文章");
        }

        articleService.addArticle(
                articleRequest.getTitle(),
                articleRequest.getContent(),
                articleRequest.getImage(),
                articleRequest.getAuthor_id()
        );
        return Result.success("添加文章成功");
    }

    /*
    * 接口: v1/deleteArticle
    * 方法: DELETE
    * 参数: id
    * 描述: 删除文章
    * */
    @CrossOrigin
    @DeleteMapping("v1/deleteArticle")
    public Result deleteArticle(@RequestBody CreateArticleRequest articleRequest) {
        if (!authorizationService.isAbleSimple(articleRequest.getU_self_id(), articleRequest.getU_self_password()))
        {
            return Result.failMSG("没有权限");
        }
        if(articleRequest.getAuthor_id() != articleRequest.getU_self_id()){
            return Result.failMSG("只能删除自己的文章");
        }

        articleService.deleteArticle(articleRequest.getId());
        return Result.success("删除文章成功");
    }

    /*
    * 接口: v1/updateArticle
    * 方法: PUT
    * 参数: id, title, content,image
    * 功能: 更新指定id的文章的标题和内容
    * */
    @CrossOrigin
    @PutMapping("v1/updateArticle")
    public Result updateArticle(@RequestBody CreateArticleRequest articleRequest) {
        if (!authorizationService.isAbleSimple(articleRequest.getU_self_id(), articleRequest.getU_self_password()))
        {
            return Result.failMSG("没有权限");
        }
        if(articleRequest.getAuthor_id() != articleRequest.getU_self_id()){
            return Result.failMSG("只能更新自己的文章");
        }
        articleService.updateArticle(articleRequest.getId(), articleRequest.getTitle(), articleRequest.getContent(), articleRequest.getImage());
        return Result.success("更新文章成功");
    }

    /*
    * 接口: v1/searchArticles
    * 方法: GET
    * 参数: 文章标题关键字search
    * 描述: 根据标题关键字查询可能匹配的文章
    * */
    @CrossOrigin
    @GetMapping("v1/searchArticles")
    public Result searchArticles(
            @RequestParam("search") String search,
            @RequestParam("u_id") int u_id,
            @RequestParam("u_password") String u_password
    ) {
        if (!authorizationService.isAbleSimple(u_id, u_password)) {
            return Result.failMSG("没有权限");
        }
        List<Article> article_search_list=  articleService.findByTitle(search);
        return Result.success(article_search_list);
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
    public Result searchArticlesById(
            @RequestParam("id") int id,
            @RequestParam("u_id") int u_id,
            @RequestParam("u_password") String u_password
    ) {
        if (!authorizationService.isAbleSimple(u_id, u_password)) {
            return Result.failMSG("没有权限");
        }
        Article article_by_id = articleService.findById(id);
        return Result.success(article_by_id);
    }



    /*
     * 接口: v1/myArticlesOrderdPaged
     * 方法: GET
     * 参数: 当前页数page,每页显示的文章数size
     * 描述: 按照更新时间排序所有的文章，且进行了分页处理
     * */
    @CrossOrigin
    @GetMapping("v1/myArticlesOrderdPaged")
    public Result myArticlesPaged(
            @RequestParam("page") int page,
            @RequestParam("size") int size,
            @RequestParam("u_id") int u_id,
            @RequestParam("u_password") String u_password
    ) {
        if (!authorizationService.isAbleSimple(u_id, u_password)) {
            return Result.failMSG("没有权限");
        }

        int totalPages = articleService.findMyArticlesOrderByUpdatedTimePaged(u_id,page,size).getTotalPages();

        List<ArticleDetailResponse> article_page = articleService.findMyArticlesOrderByUpdatedTimePaged(u_id,page,size).stream()
                .map(article -> {  //将 ArticlePaged流 对象映射为 ArticleDetailResponse 对象
                    return ArticleDetailResponse.builder() //创建一个 ArticleDetailResponse 对象
                            .id(article.getA_id())
                            .title(article.getA_title())
                            .content(article.getA_content())
                            .image(article.getA_image())
                            .author_id(article.getA_author())
                            .author_name(userService.getNameById(article.getA_author()))
                            .author_avatar(userService.getAvatarById(article.getA_author()))
                            .createdTime(article.getA_created_time())
                            .updatedTime(article.getA_updated_time())
                            .build(); //结束 对 ArticleDetailResponse 对象的构建
                }).collect(Collectors.toList()); //将映射后的 ArticleDetailResponse 对象收集到一个列表中

        PagedArticlesResponse pagedArticlesResponse = new PagedArticlesResponse(totalPages, article_page);

        return Result.success(pagedArticlesResponse);

    }

    /*
    * 接口: v1/articlesOrderByUpdatedTimePaged
    * 方法: GET
    * 参数: 当前页数page,每页显示的文章数size
    * 描述: 按照更新时间排序所有的文章，且进行了分页处理
    * */
    @CrossOrigin
    @GetMapping("v1/articlesOrderByUpdatedTimePaged")
    public Result articlesPaged(
            @RequestParam("page") int page,
            @RequestParam("size") int size,
            @RequestParam("u_id") int u_id,
            @RequestParam("u_password") String u_password
    ) {
        if (!authorizationService.isAbleSimple(u_id, u_password)) {
            return Result.failMSG("没有权限");
        }

        int totalPages = articleService.findArticlesOrderByUpdatedTimePaged(page,size).getTotalPages();

        List<ArticleDetailResponse> article_page = articleService.findArticlesOrderByUpdatedTimePaged(page,size).stream()
                .map(article -> {  //将 ArticlePaged流 对象映射为 ArticleDetailResponse 对象
                    return ArticleDetailResponse.builder() //创建一个 ArticleDetailResponse 对象
                            .id(article.getA_id())
                            .title(article.getA_title())
                            .content(article.getA_content())
                            .image(article.getA_image())
                            .author_id(article.getA_author())
                            .author_name(article.getA_author_name())
                            .author_avatar(article.getA_author_avatar())
                            .createdTime(article.getA_created_time())
                            .updatedTime(article.getA_updated_time())
                            .build(); //结束 对 ArticleDetailResponse 对象的构建
                }).collect(Collectors.toList()); //将映射后的 ArticleDetailResponse 对象收集到一个列表中

        PagedArticlesResponse pagedArticlesResponse = new PagedArticlesResponse(totalPages, article_page);

        return Result.success(pagedArticlesResponse);

    }



}
