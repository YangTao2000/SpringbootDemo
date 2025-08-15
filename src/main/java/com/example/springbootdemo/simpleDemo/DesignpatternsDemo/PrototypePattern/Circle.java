package com.example.springbootdemo.simpleDemo.DesignpatternsDemo.PrototypePattern;

/**
 * @author 25619
 * @date: 2024/11/27 10:42:02
 * @Description: 绘制圆形
 */
class Circle extends Shape {
    public Circle() {
        type = "Circle";
    }

    @Override
    public void draw() {
        System.out.println("绘制圆形");
    }
}
