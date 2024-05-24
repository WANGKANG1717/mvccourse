package com.xjd.course.mvccourse.service;

import com.xjd.course.mvccourse.model.Article;
import com.xjd.course.mvccourse.repository.ArticleRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class ArticleService {

    @Resource
    private ArticleRepository articleRepository;


    /*
    * 参数:无
    * 返回:文章列表
    * 功能:获取所有文章
    * */
    public List<Article> findArticles() {
        List<Article> articles= articleRepository.findAll();
        return articles;
    }

    /*
    * 参数:当前页数page,每页显示的文章数size
    * 返回：文章列表
    * 功能:按照更新时间排序文章，且进行了分页处理
    * */
    public Page<Article> findArticlesOrderByUpdatedTimePaged(Integer page, Integer size) {
        Pageable pageable = PageRequest.of(page, size);
        return articleRepository.findArticlesOrderByUpdatedTimePaged(pageable);
    }


    /*
    * 参数:文章id
    * 返回:文章
    * 功能:根据文章id查询文章
    * */
    public Article findById(Long id){
        return articleRepository.findById(id)   // 写一个异常处理
                .orElseThrow(()->new RuntimeException("Article not found"));
    }

    /*
    * 参数:查询标题关键字title_search
    * 返回:文章列表
    * 功能:根据标题关键字查询文章，使用like语句匹配，使用JPA
    * */
    public List<Article> findByTitle(String title_search){
        System.out.println(title_search);
        return articleRepository.findByTitleLike(title_search);
    }


    /*
    * 参数:文章标题title,文章内容content
    * 返回:文章
    * 功能:新增文章，由于设置了自增主键，所以不需要设置id,且创建时间和更新时间也会自动设置
    * */
    public Article addArticle(String title, String content, String image) {
        Article article = Article.builder()
                .title(title)
                .content(content)
                .image(image)
                .build();
        articleRepository.save(article);
        return article;
    }

    /*
    * 参数:文章id
    * 返回:无
    * 功能:删除文章
    * */
    public void deleteArticle(Long id) {
        articleRepository.deleteById(id);
    }

    /*
    * 参数:文章id,文章标题title,文章内容content
    * 返回:文章
    * 功能:更新指定id的文章的标题和内容
    * */
    public Article updateArticle(Long id, String title, String content) {
        Article article = articleRepository.findById(id).get();
        article.setTitle(title);
        article.setContent(content);
        articleRepository.save(article);
        return article;
    }

}
