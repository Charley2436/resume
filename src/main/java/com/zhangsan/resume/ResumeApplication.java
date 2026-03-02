package com.zhangsan.resume;

import org.apache.ibatis.annotations.Mapper;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import javax.swing.*;

@SpringBootApplication
@MapperScan("com.zhangsan.resume.mapper")
public class ResumeApplication {
    /*
    * 主方法：项目入口
    * @param args 命令行参数
    * */
    public static void main(String[] args) {
        SpringApplication.run(ResumeApplication.class, args);
        System.out.println("简历Web项目启动成功（访问：http://localhost:8080/front/resume）");
    }
}
