package com.example.springbootdemo.simpleDemo.DesignpatternsDemo.TemplateMethodPattern;

/**
 * @author 25619
 * @date 2024/11/27 17:18:13
 * @Description:通过模板类实现，通过抽象类实现；
 */
class Cricket extends Game {
    @Override
    void initialize() {
        System.out.println("板球游戏：初始化");
    }

    @Override
    void startPlay() {
        System.out.println("板球游戏：开始");
    }

    @Override
    void endPlay() {
        System.out.println("板球游戏：结束");
    }
}
