package com.xjd.course.finalwork.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class con_mysql {
    private String url = "jdbc:mysql://localhost:3306/articles?useUnicode=true&characterEncoding=utf-8&useSSL=false&serverTimezone=GMT%2B8";
    private String username = "root";
    private String password = "huyaoyi123";
    private String driver = "com.mysql.cj.jdbc.Driver";
}
