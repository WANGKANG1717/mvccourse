package com.xjd.course.mvccourse.controller;


import com.xjd.course.mvccourse.controller.reponse.ArticleDetailResponse;
import com.xjd.course.mvccourse.controller.reponse.ReturnType;
import com.xjd.course.mvccourse.controller.request.CreateArticleRequest;
import com.xjd.course.mvccourse.controller.request.ModifyArticleRequest;
import com.xjd.course.mvccourse.model.Article;
import com.xjd.course.mvccourse.service.ArticleService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.persistence.EntityNotFoundException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
public class ArticleController {

    // 新功能：修改文章、上传背景图片（同时能检测base64是否符合规范，如果不符合则不放入数据库）

    @Resource
    ArticleService articleService;

    /**
     * 创建稿件
     * @param createArticleRequest 稿件内容
     * @return 稿件id
     */
    @PostMapping("/article")
    public ReturnType createArticle(@RequestBody CreateArticleRequest createArticleRequest) {
        Pattern pattern = Pattern.compile("data:image/(.*?);");
        Matcher matcher = pattern.matcher(createArticleRequest.getImage());
        String suffix = "";
        if (matcher.find()) {
            suffix = matcher.group(1);
        }

        String base64 = "";
        if(suffix != "") {
            base64 = createArticleRequest.getImage().replaceFirst("data:image/" + suffix + ";base64,", "");
        }
        Long id = articleService.createArticle(createArticleRequest.getTitle(), createArticleRequest.getContent(), base64, suffix);
        return ReturnType.builder().state(200).msg("成功创建稿件").data(id).build();
    }

    /**
     * 修改
     * @param modifyArticleRequest
     * @return 稿件id
     */
    @PutMapping("/article/{articleId}")
    public ReturnType modifyArticle(@RequestBody ModifyArticleRequest modifyArticleRequest) {
        Pattern pattern = Pattern.compile("data:image/(.*?);");
        Matcher matcher = pattern.matcher(modifyArticleRequest.getImage());
        String suffix = "";
        if (matcher.find()) {
            suffix = matcher.group(1);
        }
        String base64 = "";
        if(suffix != "") {
            base64 = modifyArticleRequest.getImage().replaceFirst("data:image/" + suffix + ";base64,", "");
        }
        Long id = articleService.updateArticle(modifyArticleRequest.getId(), modifyArticleRequest.getTitle(), modifyArticleRequest.getContent(), base64, suffix);
        return ReturnType.builder().state(200).msg("成功修改稿件").data(id).build();
    }

    /**
     * 获取稿件列表
     * @return 稿件列表
     */
    @GetMapping("/articles")
    public ReturnType getArticles() {
        List<Article> list = articleService.getAllArticles();
        List<ArticleDetailResponse> ret = new ArrayList<>();
        for(Article a : list) {
            String base64 = "";
            if(!a.getImageSuffix().equals("")) {
                base64 = "data:image/" + a.getImageSuffix() + ";base64," + Base64.getEncoder().encodeToString(a.getImage());
            }
            ret.add(new ArticleDetailResponse(a.getId(), a.getTitle(), a.getContent(), base64, a.getCreateTime(), a.getUpdateTime()));
        }
        return ReturnType.builder().state(200).msg("成功获取稿件列表").data(ret).build();
    }

    /**
     * 获取稿件
     * @param id 稿件id
     * @return 稿件
     */
    @GetMapping("/article")
    public ReturnType getArticle(Long id) {
        try {
            Article article = articleService.getArticle(id);
            String base64 = "";
            if(!article.getImageSuffix().equals("")) {
                base64 = "data:image/" + article.getImageSuffix() + ";base64," + Base64.getEncoder().encodeToString(article.getImage());
            }
            ArticleDetailResponse articleDetailResponse = new ArticleDetailResponse(article.getId(), article.getTitle(), article.getContent(), base64, article.getCreateTime(), article.getUpdateTime());
            return ReturnType.builder().state(200).msg("成功获取稿件" + id).data(articleDetailResponse).build();
        } catch (EntityNotFoundException e) {
            return ReturnType.builder().state(404).msg("未找到稿件" + id).build();
        }
    }

}
