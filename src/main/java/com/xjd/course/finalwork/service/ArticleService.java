package com.xjd.course.finalwork.service;
import com.xjd.course.finalwork.model.article;
import com.xjd.course.finalwork.repository.ArticleRepository;
import com.xjd.course.finalwork.model.con_mysql;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.sql.*;
import java.util.Base64;

public class ArticleService implements ArticleRepository {


    @Override
    public article getArticleById(int id) throws SQLException, IOException {
        con_mysql con = new con_mysql();
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        Connection connection = DriverManager.getConnection(con.getUrl(), con.getUsername(), con.getPassword());
        System.out.println("数据库连接成功");
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery("select * from article where id = " + id);
        article article = new article();
        System.out.println("查询成功");
        //返回第一个结果
        if (resultSet.next()) {
            article.setId(resultSet.getInt("id"));
            article.setTitle(resultSet.getString("title"));
            article.setText(resultSet.getString("text"));
            article.setImg(resultSet.getString("img"));
        }
        resultSet.close();
        statement.close();
        connection.close();
        return article;
    }

    @Override
    public int createArticle(article article) throws SQLException {
        con_mysql con = new con_mysql();
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        Connection connection = DriverManager.getConnection(con.getUrl(), con.getUsername(), con.getPassword());
        System.out.println("数据库连接成功");
        Statement statement = connection.createStatement();
        statement.executeUpdate("insert into article (title, text) values ('" + article.getTitle() + "', '" + article.getText() + "')");
        System.out.println("插入成功");
        //返回id
        ResultSet resultSet = statement.executeQuery("select last_insert_id()");
        resultSet.next();
        int id = resultSet.getInt(1);
        resultSet.close();
        statement.close();
        connection.close();
        return id;
    }

    @Override
    public int insertImg(int id, String imgName) throws SQLException, IOException {
        con_mysql con = new con_mysql();
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        Connection connection = DriverManager.getConnection(con.getUrl(), con.getUsername(), con.getPassword());
        System.out.println("数据库连接成功");
        Statement statement = connection.createStatement();
        statement.executeUpdate("update article set img = '" + imgName + "' where id = " + id);
        System.out.println("插入成功");
        statement.close();
        connection.close();
        return id;
    }


}
