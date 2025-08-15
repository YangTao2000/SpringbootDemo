package com.example.springbootdemo.simpleDemo.DesignpatternsDemo.ObserverPattern;

import java.util.ArrayList;
import java.util.List;

/**
 * @author 25619
 * @date 2024/11/27 17:12:52
 * @Description:对象
 */
public class ConcreteSubject implements Subject{
    private List<Observer> observers = new ArrayList<>();

    @Override
    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(String message) {
        for (Observer observer : observers) {
            observer.update(message);
        }
    }
}
