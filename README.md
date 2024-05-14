# mvc-course

#### 介绍
学生教学课程工程.基本的mvc分层和jpa例子.




#### 教程

1.  controller用来放置控制器[controller](src%2Fmain%2Fjava%2Fcom%2Fxjd%2Fcourse%2Fmvccourse%2Fcontroller)
    * @RestController注解用来注册一个控制器.并且表面这个控制器是restful的接口
      </br></br>
2. service层用来放置服务 [service](src%2Fmain%2Fjava%2Fcom%2Fxjd%2Fcourse%2Fmvccourse%2Fservice)
    * @Service 注解用来注册一个服务. 
    * 注册之后此服务就会被spring的factory管理.就可以通过注入给controlle提供服务
      </br></br>
4. repository层用来放置对数据库的操作 [repository](src%2Fmain%2Fjava%2Fcom%2Fxjd%2Fcourse%2Fmvccourse%2Frepository)
    * @Repository 注解用来注册一个jpa的数据库操作接口.
    * 基本的实现是 public interface XXXRepository extends JpaRepository<你的模型class, 模型里的主键类型>
    </br></br>
4. model层用来放置数据模型 [model](src%2Fmain%2Fjava%2Fcom%2Fxjd%2Fcourse%2Fmvccourse%2Fmodel)
    * @Entity声明一个模型
    * @Table(name = "表名") 注解会关联到表名
    * 在id字段上 使用注解 就会指定主键类型为自增.当然需要数据字段也要对应为自增主键才行
      * @Id
      * @GeneratedValue(strategy = GenerationType.IDENTITY)
    * 在字段上使用 @Column(name = "字段名") 就会把模型里的字段对应到表字段.  如果你的字段名和数据库名一致. 比如表里叫user_name. 模型字段叫 userName那就可以不写注解
    * 在字段上使用 @CreatedDate 就可以给字段默认的设置上创建时间. 但是别忘了给创建时间设置 @Column(updatable = false) .这样每一次修改时值就不会改变.字段也必须是日期类型的
    * 在字段上使用 @LastModifiedDate 就可以给字段默认的设置上修改时间. 字段也必须是日期类型的.只要每一次update操作.这个字段对应的值就会实时刷新修改时间

#### 使用说明

1.  项目启动时默认会使用 application-default.yml 的配置文件
2.  如果指定 profile就会使用对应的配置文件启动工程. 比如设置为dev 那就会用dev的配置文件


