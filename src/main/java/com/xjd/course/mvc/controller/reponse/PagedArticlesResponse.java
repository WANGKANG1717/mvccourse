package com.xjd.course.mvc.controller.reponse;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.List;

@Getter
@Setter
@Schema(description = "返回的分页文章列表")
public class PagedArticlesResponse {
    private int totalPages;
    private List<ArticleDetailResponse> articles;

    public PagedArticlesResponse(int totalPages, List<ArticleDetailResponse> articles) {
        this.totalPages = totalPages;
        this.articles = articles;
    }

}
