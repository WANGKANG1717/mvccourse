package com.xjd.course.finalwork.controller;
import java.util.Base64;
import com.xjd.course.finalwork.model.article;
import org.apache.coyote.Request;
import org.springframework.web.bind.annotation.*;

import java.awt.datatransfer.DataFlavor;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.SQLException;
import java.util.Map;
import com.xjd.course.finalwork.service.ArticleService;
import org.springframework.web.multipart.MultipartFile;

@RestController
public class FirstController {

    @GetMapping("/hello-world")
    public Map<String, Object> helloWorld() {
        return Map.of("message", "hello world !");
    }

    //根据id查询数据库中的文章
    @CrossOrigin(origins = "http://localhost:5173")
    @PostMapping("/article")
    public article getArticleById(@RequestParam("id") int id) throws SQLException, IOException {
        ArticleService articleService = new ArticleService();
        return articleService.getArticleById(id);
    }

    //插入文章
    @CrossOrigin(origins = "http://localhost:5173")
    @PostMapping("/article/create")
    public int createArticle(@RequestParam("title") String title,
                             @RequestParam("text") String text
//                             @RequestParam("img") String image

    ) throws SQLException {
        ArticleService articleService = new ArticleService();
        article article = new article();
        article.setTitle(title);
        article.setText(text);
//        article.setImage(image);
        return articleService.createArticle(article);
    }
    //插入img
    @CrossOrigin(origins = "http://localhost:5173")
    @PostMapping("/article/upload")
    public int uploadImg(@RequestParam("id") int id,
                         @RequestParam("file") MultipartFile file) throws SQLException, IOException {
        String message = "";
        String imgName = "";
        System.out.println("id: " + id);
        try{
            byte[] bytes = file.getBytes();
            //C:\Users\HYY\Desktop\各种资料\各科资料\敏捷web\新建文件夹\vite-project\public
            //根据id创建文件夹
            Path path = Paths.get("C:\\Users\\HYY\\Desktop\\各种资料\\各科资料\\敏捷web\\新建文件夹\\vite-project\\public\\" + id);
            Files.createDirectories(path);
            //保存图片
            path = Paths.get("C:\\Users\\HYY\\Desktop\\各种资料\\各科资料\\敏捷web\\新建文件夹\\vite-project\\public\\" + id + "/" + file.getOriginalFilename());
            Files.write(path, bytes);
            imgName = file.getOriginalFilename();
            message = "You successfully uploaded '" + file.getOriginalFilename() + "'";
        } catch (IOException e) {
            message = "FAIL to upload '" + file.getOriginalFilename() + "' due to error: " + e.getMessage();
        }
        ArticleService articleService = new ArticleService();
        return articleService.insertImg(id, imgName);
    }


}
