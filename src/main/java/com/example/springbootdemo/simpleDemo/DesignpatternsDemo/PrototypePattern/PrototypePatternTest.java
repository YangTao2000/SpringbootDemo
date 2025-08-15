package com.example.springbootdemo.simpleDemo.DesignpatternsDemo.PrototypePattern;

/**
 * @author 25619
 * @date 2024/11/27 10:47:26
 * @Description: 原型模式是一种创建型设计模式，它用于通过复制已有对象来创建新的对象，
 * 而无需使用显式的构造函数调用。
 * 原型模式允许我们在运行时动态地复制对象，而不是依赖于预定义的类构造函数。
 */
public class PrototypePatternTest {
    public static void main(String[] args) {
        Shape circle = new Circle();
        Shape clonedCircle = (Shape) circle.clone();
        clonedCircle.draw(); // 输出：绘制圆形
        System.out.println(circle==clonedCircle);

        Shape rectangle = new Rectangle();
        Shape clonedRectangle = (Shape) rectangle.clone();
        clonedRectangle.draw(); // 输出：绘制矩形
        System.out.println(rectangle==clonedRectangle);

        Shape triangle=new Triangle();
        Shape clonetriangle=(Shape) triangle.clone();
        clonetriangle.clone(); // 输出：绘制矩形
        System.out.println(triangle==clonetriangle);
    }
}
