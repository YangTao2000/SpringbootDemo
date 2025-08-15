package com.example.springbootdemo.simpleDemo.DesignpatternsDemo.PrototypePattern;

/**
 * @author 25619
 * @date 2024/11/27 10:42:05
 * @Description:绘制矩形
 */
class Rectangle extends Shape {
    public Rectangle() {
        type = "Rectangle";
    }

    @Override
    public void draw() {
        System.out.println("绘制矩形");
    }
}
