package com.example.springbootdemo.simpleDemo.DesignpatternsDemo.singletonDemo;

/**
 * @Author: YANGTAO
 * @Date: 2024/02/02 16:37
 * @Description:懒汉式： 在第一次需要使用实例时才创建对象。在多线程环境下，可能会存在竞争条件，需要考虑线程安全问题
 **/
// 单例类
public class Singleton {
    private static Singleton instance;

    // 私有构造函数，防止外部实例化
    private Singleton() {}

    // 全局访问点，获取唯一实例
    public static synchronized Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }

    // 其他实例方法
    public void doSomething() {
        // ...
    }
}