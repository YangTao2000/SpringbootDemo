package com.example.springbootdemo.initStart.applicationListener;

import org.springframework.context.ApplicationEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;

/**
 * @Author: YANGTAO
 * @Date: 2024/01/04 15:39
 * @Description:ApplicationListener 是spring提供的一个监听器，它可以实现一个简单的发布-订阅功能，用有点外行但最简单通俗的话来解释：
 * 监听到主业务在执行到了某个节点之后，在监听器里面做出相应的其它业务变更。
 **/
@Component
public class MyApplicationListener implements ApplicationListener {
    @Override
    public void onApplicationEvent(ApplicationEvent applicationEvent) {
        System.out.println("在MyInitStart3中添加初始下方法"+applicationEvent);
    }
}
