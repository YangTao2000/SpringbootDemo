package com.example.springbootdemo.simpleDemo.DesignpatternsDemo.ProxyPattern.ProxyStaticDemo;

/**
 * @Author: YANGTAO
 * @Date: 2024/02/02 16:35
 * @Description:静态代理测试
 **/

//测试一下
public class TestProxy {
    // 使用代理类进行操作
    public static void main(String[] args) {
        //接口=实现类，picture是Picture接口的一个实例
        Picture realpicture=new RealPicture("被代理中");
        Picture picture=new ProxyPicture(realpicture);
        picture.display();
    }
}