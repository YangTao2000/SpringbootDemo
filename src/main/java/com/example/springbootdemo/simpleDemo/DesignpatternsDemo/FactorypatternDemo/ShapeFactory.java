package com.example.springbootdemo.simpleDemo.DesignpatternsDemo.FactorypatternDemo;

/**
 * @author 25619
 * @date 2024/11/27 09:09:02
 * @Description:工厂模式工厂类
 */
public class ShapeFactory {
    public Shape createShape(String shapeType) {
        if ("circle".equalsIgnoreCase(shapeType)) {
            return new Circle();
        } else if ("rectangle".equalsIgnoreCase(shapeType)) {
            return new Rectangle();
        }
        return null;
    }
}