package com.xjd.course.mvccourse.repository;

import com.xjd.course.mvccourse.model.Article;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ArticleRepository extends JpaRepository<Article, Long> {

    /*
    * 原生SQL查询
    * 功能:根据标题关键字查询文章，使用like语句匹配，使用原生SQL
    * */
    @Query(value = "SELECT * FROM t_article1 WHERE title LIKE %:title%", nativeQuery = true)
    List<Article> findByTitleLike(@Param("title") String title);

    /*
    * 功能:按照更新时间排序文章，且进行了分页处理
    * */
    @Query(value = "SELECT * FROM t_article1 ORDER BY updated_time DESC", nativeQuery = true)
    Page<Article> findArticlesOrderByUpdatedTimePaged(Pageable pageable);
}
