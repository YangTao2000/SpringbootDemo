package com.example.springbootdemo.simpleDemo.DesignpatternsDemo.ObserverPattern;

/**
 * @author 25619
 * @date 2024/11/27 17:12:45
 * @Description:
 */
public interface Subject {
    void addObserver(Observer observer);
    void removeObserver(Observer observer);
    void notifyObservers(String message);
}
