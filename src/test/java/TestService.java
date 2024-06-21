import com.xjd.course.finalwork.model.article;
import com.xjd.course.finalwork.model.con_mysql;
import com.xjd.course.finalwork.service.ArticleService;
import org.junit.Test;

import java.io.IOException;
import java.sql.*;

import static org.junit.Assert.*;
public class TestService {
    //Todo getArticleById
    @Test public void should_return_article_when_id_is_1() throws SQLException, IOException {
        ArticleService classUnderTest = new ArticleService();
        assertEquals("语文", classUnderTest.getArticleById(1).getTitle());
    }
    //Todo createArticle
    @Test public void should_return_id_when_insert_article() throws SQLException {
        ArticleService classUnderTest = new ArticleService();
        article article = new article();
        article.setTitle("数学");
        article.setText("数学是一门很有趣的学科");
        con_mysql con = new con_mysql();
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        Connection connection = DriverManager.getConnection(con.getUrl(), con.getUsername(), con.getPassword());
        Statement statement = connection.createStatement();
        //查询数据库中最大的id
        ResultSet resultSet = statement.executeQuery("select max(id) from article");
        resultSet.next();
        int id = resultSet.getInt(1) + 1;
        resultSet.close();
        statement.close();
        connection.close();
        assertEquals(id, classUnderTest.createArticle(article));

    }
    //Todo insertImg
    @Test public void should_return_1_when_insert_img() throws SQLException, IOException {
        ArticleService classUnderTest = new ArticleService();
        assertEquals(45, classUnderTest.insertImg(45, "img"));
    }
}
