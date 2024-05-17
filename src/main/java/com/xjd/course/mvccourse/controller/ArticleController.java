package com.xjd.course.mvccourse.controller;

import com.xjd.course.mvccourse.controller.reponse.ArticleDetailResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


import java.util.Collections;
import java.util.List;

@RestController
public class ArticleController {

    @GetMapping("v1/articles")
    List<ArticleDetailResponse> articles() {
        return Collections.emptyList();
    }

}
