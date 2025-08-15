package com.example.springbootdemo.simpleDemo.DesignpatternsDemo.TemplateMethodPattern;

/**
 * @author 25619
 * @date 2024/11/27 17:18:32
 * @Description:模板方法模式是一种行为型设计模式，它定义一个算法的骨架，而将具体的实现步骤延迟到子类中。
 * 模板方法模式使得子类可以在不改变算法结构的情况下重新定义算法的某些步骤
 */
public class TemplateMethodPatternTest {
    public static void main(String[] args) {
        Game cricket = new Cricket();
        cricket.play();
// 输出：
// 板球游戏：初始化
// 板球游戏：开始
// 板球游戏：结束

        Game football = new Football();
        football.play();
// 输出：
// 足球游戏：初始化
// 足球游戏：开始
// 足球游戏：结束
    }
}
