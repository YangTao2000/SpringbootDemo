package com.example.springbootdemo.simpleDemo.DesignpatternsDemo.FactorypatternDemo;

/**
 * @author 25619
 * @date 2024/11/27 09:11:42
 * @Description:
 */
public class Rectangle implements Shape {
    @Override
    public void draw() {
        System.out.println("绘制矩形");
    }
}