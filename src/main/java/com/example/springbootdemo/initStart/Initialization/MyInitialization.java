package com.example.springbootdemo.initStart.Initialization;

import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

/**
 * @Author: YANGTAO
 * @Date: 2024/01/04 15:29
 * @Description: InitializingBean 是 Spring 框架中的一个接口，
 * 用于在 Bean 初始化完成后执行特定的操作。它定义了一个方法 afterPropertiesSet()，当 Bean 的属性设置完成后会被调用。
 **/
@Component
public class MyInitialization implements InitializingBean {
    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("初始化=====开始");
        System.out.println("在MyInitStart2中添加初始下方法");
    }
}
