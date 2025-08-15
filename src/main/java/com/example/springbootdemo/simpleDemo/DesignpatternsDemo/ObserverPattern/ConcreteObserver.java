package com.example.springbootdemo.simpleDemo.DesignpatternsDemo.ObserverPattern;

/**
 * @author 25619
 * @date 2024/11/27 17:12:28
 * @Description:观察者
 */
public class ConcreteObserver implements Observer{
    private String name;

    public ConcreteObserver(String name) {
        this.name = name;
    }

    @Override
    public void update(String message) {
        System.out.println(name + " 收到消息：" + message);
    }
}
