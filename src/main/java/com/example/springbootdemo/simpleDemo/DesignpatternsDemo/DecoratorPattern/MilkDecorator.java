package com.example.springbootdemo.simpleDemo.DesignpatternsDemo.DecoratorPattern;

/**
 * @author 25619
 * @date 2024/11/27 16:40:03
 * @Description:
 */
public class MilkDecorator extends CoffeeDecorator{
    public MilkDecorator(Coffee coffee) {
        super(coffee);
    }
    @Override
    public double getCost() {
        return super.getCost() + 2.0;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + "，加牛奶";
    }
}
