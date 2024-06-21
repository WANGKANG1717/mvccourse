package com.xjd.course.mvc.service;

import com.xjd.course.mvc.dto.ArticleDto;
import com.xjd.course.mvc.model.Article;
import com.xjd.course.mvc.repository.ArticleRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static com.xjd.course.mvc.service.ManageService.convertTimestampToLocalDateTime;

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
     * 返回：所有的当前用户的文章列表
     * 功能:按照更新时间排序文章，且进行了分页处理
     * */
    public Page<Article> findMyArticlesOrderByUpdatedTimePaged(Integer u_id,Integer page, Integer size) {
        Pageable pageable = PageRequest.of(page, size);
        return articleRepository.findMyArticlesOrderByUpdatedTimePaged(pageable,u_id);
    }

    /*
    * 参数:当前页数page,每页显示的文章数size
    * 返回：所有的文章列表
    * 功能:按照更新时间排序文章，且进行了分页处理
    * */
    public Page<ArticleDto> findArticlesOrderByUpdatedTimePaged(Integer page, Integer size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Object[]> results = articleRepository.findArticlesOrderByUpdatedTimePaged(pageable);

        int i = 0;
        //        打印rawPage的内容
        for (Object[] obj : results) {
            System.out.println("第" + i + "行数据：");

            for (Object o : obj) {
                System.out.println(o);
            }
            System.out.println("");
            i++;
        }

        List<ArticleDto> dtos = results.stream().map(result -> new ArticleDto(
                (Integer) result[0],  // a_id
                (String) result[1],   // a_title
                (String) result[2],   // a_content
                (String) result[3],   // a_image
                (Integer) result[4],  // a_author
                (String) result[7],   // a_author_name
                (String) result[8],   // a_author_avatar
                (LocalDateTime) convertTimestampToLocalDateTime(result[5]), // a_created_time
                (LocalDateTime) convertTimestampToLocalDateTime(result[6])  // a_updated_time
        )).collect(Collectors.toList());

        return new PageImpl<>(dtos, pageable, results.getTotalElements());


    }


    /*
    * 参数:文章id
    * 返回:文章
    * 功能:根据文章id查询文章
    * */
    public Article findById(int id){
        return articleRepository.findById(id)   // 写一个异常处理
                .orElseThrow(()->new RuntimeException("Article not found"));
    }

    /*
    * 参数:查询标题关键字title_search
    * 返回:文章列表
    * 功能:根据标题关键字查询文章，使用like语句匹配，使用JPA
    * */
    public List<Article> findByTitle(String title_search){
        System.out.println("title_search: " + title_search);
        return articleRepository.findByTitleLike(title_search);
    }


    /*
    * 参数:文章标题title,文章内容content
    * 返回:文章
    * 功能:新增文章，由于设置了自增主键，所以不需要设置id,且创建时间和更新时间也会自动设置
    * */
    public Article addArticle(String title, String content, String image, int authorId) {
        Article article = Article.builder()
                .a_title(title)
                .a_content(content)
                .a_image(image)
                .a_author(authorId)
                .build();
        articleRepository.save(article);
        return article;
    }

    /*
    * 参数:文章id
    * 返回:无
    * 功能:删除文章
    * */
    public void deleteArticle(int id) {
        articleRepository.deleteById(id);
    }

    /*
    * 参数:文章id,文章标题title,文章内容content
    * 返回:文章
    * 功能:更新指定id的文章的标题和内容
    * */
    public Article updateArticle(int id, String title, String content, String image) {
        Article article = articleRepository.findById(id).get();
        if (title != null) {
            article.setA_title(title);
        }
        if (content != null) {
            article.setA_content(content);
        }
        if(image != null){
            article.setA_image(image);
        }
        articleRepository.save(article);
        return article;
    }

}
