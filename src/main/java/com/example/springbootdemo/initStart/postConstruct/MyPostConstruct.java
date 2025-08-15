package com.example.springbootdemo.initStart.postConstruct;

import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;

/**
 * @Author: YANGTAO
 * @Date: 2024/01/04 15:44
 * @Description:‌PostConstruct注解‌是Java EE规范的一部分，主要用于在Spring框架中标记一个方法，该方法的执行时机是在依赖注入完成后。
 * 使用@PostConstruct注解的方法通常用于执行一些初始化操作，如设置初始值、启动定时任务、初始化数据库连接等。
 **/
@Component
public class MyPostConstruct {
    @PostConstruct
    public void run() {
        System.out.println("在MyInitStart6中添加初始下方法");
    }
}
