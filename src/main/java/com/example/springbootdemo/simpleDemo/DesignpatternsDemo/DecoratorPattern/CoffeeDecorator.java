package com.example.springbootdemo.simpleDemo.DesignpatternsDemo.DecoratorPattern;

/**
 * @author 25619
 * @date 2024/11/27 16:39:15
 * @Description:装饰类
 */
public class CoffeeDecorator implements Coffee{
    protected Coffee decoratedCoffee;

    public CoffeeDecorator(Coffee coffee) {
        this.decoratedCoffee = coffee;
    }

    @Override
    public double   getCost() {
        return decoratedCoffee.getCost();
    }

    @Override
    public String getDescription() {
        return decoratedCoffee.getDescription();
    }
}
