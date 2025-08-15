package com.example.springbootdemo.simpleDemo.DesignpatternsDemo.singletonDemo;

/**
 * @Author: YANGTAO
 * @Date: 2024/02/02 16:35
 * @Description: 单例饿加载，在系统加载时，直接加载。
 **/

public class PreloadSingleton {

    public static PreloadSingleton instance = new PreloadSingleton();

    //其他的类无法实例化单例类的对象
    private PreloadSingleton() {};

    public static PreloadSingleton getInstance() {
        return instance;
    }
}
