package com.example.springbootdemo.simpleDemo.DesignpatternsDemo.ObserverPattern;

/**
 * @author 25619
 * @date 2024/11/27 17:14:10
 * @Description:观察者模式是一种行为型设计模式，它定义了一种一对多的依赖关系，让多个观察者对象同时监听一个主题对象的状态变化。
 * 当主题对象的状态发生改变时，所有依赖于它的观察者对象都会收到通知并自动更新。
 * 监听器是基于观察者模式。
 */
public class ObserverPatternTest {
    public static void main(String[] args) {

        ConcreteSubject subject = new ConcreteSubject();

        Observer observer1 = new ConcreteObserver("Observer1");
        Observer observer2 = new ConcreteObserver("Observer2");

        subject.addObserver(observer1);
        subject.addObserver(observer2);

        subject.notifyObservers("新消息：这是一条观察者模式的示例");
        // 输出：
        // Observer1 收到消息：新消息：这是一条观察者模式的示例
        // Observer2 收到消息：新消息：这是一条观察者模式的示例
    }
}
