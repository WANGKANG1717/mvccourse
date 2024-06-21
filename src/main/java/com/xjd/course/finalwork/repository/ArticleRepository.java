package com.xjd.course.finalwork.repository;
import com.xjd.course.finalwork.model.article;

import java.io.IOException;
import java.sql.SQLException;

public interface ArticleRepository {
    article getArticleById(int id) throws SQLException, IOException;
    int createArticle(article article) throws SQLException;
    int insertImg(int id, String img) throws SQLException, IOException;
}
