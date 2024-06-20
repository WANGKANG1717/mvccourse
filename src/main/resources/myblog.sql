
CREATE DATABASE IF NOT EXISTS myblog;
USE myblog;

DROP TABLE IF EXISTS t_article;
CREATE TABLE t_article (
    id      BIGINT AUTO_INCREMENT               COMMENT '序号',
    title   VARCHAR(255)            NOT NULL    COMMENT '标题',
    content TEXT                    NOT NULL    COMMENT '内容',
    image   MEDIUMBLOB                          COMMENT '背景',
    image_suffix    VARCHAR(4)                  COMMENT '图片后缀',
    create_time TIMESTAMP           NOT NULL DEFAULT CURRENT_TIMESTAMP  COMMENT '创建时间',
    update_time TIMESTAMP           NOT NULL DEFAULT CURRENT_TIMESTAMP  COMMENT '修改时间',
    PRIMARY KEY(id)
);