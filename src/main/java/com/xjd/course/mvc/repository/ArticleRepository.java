package com.xjd.course.mvc.repository;

import com.xjd.course.mvc.dto.ArticleDto;
import com.xjd.course.mvc.model.Article;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ArticleRepository extends JpaRepository<Article, Integer> {

    /*
    * 原生SQL查询
    * 功能:根据标题关键字查询文章，使用like语句匹配，使用原生SQL
    * */
    @Query(value = "SELECT * FROM article WHERE a_title LIKE %:title%", nativeQuery = true)
    List<Article> findByTitleLike(@Param("title") String title);

    /*
    * 功能:按照更新时间排序文章列表，且进行了分页处理
    * */
    @Query(nativeQuery = true,
            value = "SELECT article.*,user.u_name AS a_author_name,user.u_avatar AS a_author_avatar " +
                    "FROM article " +
                    "JOIN `user` on article.a_author = `user`.u_id " +
                    "ORDER BY a_updated_time DESC")
    Page<Object[]> findArticlesOrderByUpdatedTimePaged(Pageable pageable);

    /*
     * 功能:按照更新时间排序用户自己的文章列表，且进行了分页处理
     * */
    @Query(value = "SELECT * FROM article WHERE a_author = :u_id ORDER BY a_updated_time DESC", nativeQuery = true)
    Page<Article> findMyArticlesOrderByUpdatedTimePaged(Pageable pageable,@Param("u_id") Integer u_id);
}
