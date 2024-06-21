# 第二小组后端
这是敏捷开发课程第二小组的后端

前后端分离的博客系统的后端

SpringBoot + JPA + MySQL + Swagger + Lombok  + Gradle + Git的服务器后端

组长:陈邦昕

组员:上官芝晏 刘帅 齐子实

分工:
1. 陈邦昕:负责项目的搭建和数据库设计,实现 用户管理,角色管理,权限管理，RBAC模型实现，辅助实现了登陆功能
2. 上官芝晏:负责实现了用户注册,邮件发送功能
3. 刘帅:负责实现了用户信息修改,用户信息查询，用户注销账户，用户密码找回
4. 齐子实:负责实现了用户登录功能


#### 零.使用说明
请先修改resource/application.yml中mail里的username为你的qq邮箱，password为你qq邮箱开启SMTP服务后返回的密码（不是qq密码）


#### 一.功能介绍

1. 本项目使用了springboot框架,使用了jpa来操作数据库.使用了swagger来生成api文档
2. 本项目使用了lombok来简化代码.使用了mapstruct来简化对象转换
3. 本项目使用了gradle来管理依赖.使用了git来管理代码
4. 本项目功能主要包括用户注册,用户登录,用户信息修改,用户管理,角色管理
5. 本项目实现了角色权限控制，采用了RBAC模型

#### 二.数据库设计

1. 数据库设计如下图设计
![Image](/image/数据库模型.png)


#### 三.MVC设计

1. 本项目遵循基本的JPA的MVC设计模式
    * model层用来放置数据模型(为如用户,角色，文章等实体设计了实体类)
    * repository层用来放置对数据库的操作(复杂的数据库操作使用了原生SQL)
    * service层用来放置服务()
    * controller层用来放置控制器
    * 本项目还使用了dto层来放置数据传输对象.用来前后端传输数据
2. 本项目的接口详见swagger文档
    * swagger文档地址是 http://localhost:8080/swagger-ui/index.html
    * 本项目的接口主要包括用户注册,用户登录,用户信息修改,用户管理,角色管理
    * 本项目实现了角色权限控制，采用了RBAC模型

#### 四.快速启动
1.拉取本项目之后,请先修改resource/application.yml中mail里的username为你的qq邮箱，password为你qq邮箱开启SMTP服务后返回的密码（不是qq密码）
2.需要配置好JAVA环境
3.需要配置好gradle环境
4.需要搭建好数据库环境，并且把resource/application.yml中的数据库配置改为你的数据库配置
5.运行MvcCourseApplication.java主函数，即可启动后端服务器项目

#### 五.简要展示
1.接口展示如下
![Image](/image/接口展示图片1.png)
![Image](/image/接口展示图片2.png)
![Image](/image/接口展示图片3.png)
![Image](/image/接口展示图片4.png)

2.后端部分结果测试
![Image](/image/接口测试结果1.png)
![Image](/image/接口测试结果2.png)






