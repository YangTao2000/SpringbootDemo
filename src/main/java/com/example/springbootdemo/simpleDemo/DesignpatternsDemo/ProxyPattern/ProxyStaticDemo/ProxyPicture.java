package com.example.springbootdemo.simpleDemo.DesignpatternsDemo.ProxyPattern.ProxyStaticDemo;

//创建代理类
public class ProxyPicture implements Picture{
    //这是对被代理类的一个引用
    private RealPicture realPicture;
    private Picture picture;
    //代理类的有参构造方法
    public ProxyPicture(Picture picture){
        this.picture=picture;
    }

    //代理类重写display方法
    public void display(){
        System.out.println("开始代理：Proxy picture display");
        picture.display();
        System.out.println("结束代理：Proxy picture display");
    }
}