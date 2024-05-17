package com.xjd.course.mvccourse.service;

import com.xjd.course.mvccourse.model.Article;
import com.xjd.course.mvccourse.repository.ArticleRepository;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class ArticleService {

    @Resource
    private ArticleRepository articleRepository;

    public List<Article> findArticles() {
        List<Article> articles= articleRepository.findAll();
        return articles;
    }

//    新增文章的方法，无id参数，有tilte和content参数，还需自动设置createdTime
//    其根据主键id自增来新增文
    public Article addArticle(String title, String content) {
        Article article = Article.builder()
                .title(title)
                .content(content)
                .build();
        articleRepository.save(article);
        return article;
    }

//    根据id删除文章
    public void deleteArticle(Long id) {
        articleRepository.deleteById(id);
    }

//    更新指定id的文章
    public Article updateArticle(Long id, String title, String content) {
        Article article = articleRepository.findById(id).get();
        article.setTitle(title);
        article.setContent(content);
        articleRepository.save(article);
        return article;
    }

}
