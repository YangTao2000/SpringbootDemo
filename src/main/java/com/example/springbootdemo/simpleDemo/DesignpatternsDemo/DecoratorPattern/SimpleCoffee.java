package com.example.springbootdemo.simpleDemo.DesignpatternsDemo.DecoratorPattern;

/**
 * @author 25619
 * @date 2024/11/27 16:38:42
 * @Description:
 */
public class SimpleCoffee implements Coffee{
    @Override
    public double getCost() {
        return 5.0;
    }

    @Override
    public String getDescription() {
        return "普通咖啡";
    }
}
