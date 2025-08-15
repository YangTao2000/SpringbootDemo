package com.example.springbootdemo.simpleDemo.DesignpatternsDemo.FactorypatternDemo;

/**
 * @author 25619
 * @date 2024/11/27 09:12:35
 * @Description: 工厂模式根据不同的参数生成不同的对象。
 */
public class FactoryTest {

    public static void main(String[] args) {
        ShapeFactory factory = new ShapeFactory();
        Shape circle = factory.createShape("circle");
        circle.draw(); // 输出：绘制圆形

        Shape rectangle = factory.createShape("rectangle");
        rectangle.draw(); // 输出：绘制矩形
    }
}
