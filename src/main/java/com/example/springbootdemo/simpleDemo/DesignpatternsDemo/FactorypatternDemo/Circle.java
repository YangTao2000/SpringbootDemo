package com.example.springbootdemo.simpleDemo.DesignpatternsDemo.FactorypatternDemo;

/**
 * @author 25619
 * @date 2024/11/27 09:11:00
 * @Description:
 */
public class Circle implements Shape {
    @Override
    public void draw() {
        System.out.println("绘制圆形");
    }
}