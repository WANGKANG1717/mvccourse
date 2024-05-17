package com.xjd.course.mvccourse.repository;

import com.xjd.course.mvccourse.controller.request.CreateArticleRequest;
import com.xjd.course.mvccourse.model.T_article;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

public interface ArticleRepository extends JpaRepository<T_article,Integer> {



    @Modifying
    @Transactional
    @Query(value = "insert into t_article(title,content,created_time) values(?1,?2)",nativeQuery = true)
    void createArticle(String title, String content);
}
