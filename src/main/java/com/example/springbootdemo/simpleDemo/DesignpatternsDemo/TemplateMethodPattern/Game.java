package com.example.springbootdemo.simpleDemo.DesignpatternsDemo.TemplateMethodPattern;

/**
 * @author 25619
 * @date 2024/11/27 17:18:03
 * @Description:抽象类
 */
abstract class Game {
    abstract void initialize();
    abstract void startPlay();
    abstract void endPlay();

    // 模板方法
    public final void play() {
        initialize();
        startPlay();
        endPlay();
    }
}

