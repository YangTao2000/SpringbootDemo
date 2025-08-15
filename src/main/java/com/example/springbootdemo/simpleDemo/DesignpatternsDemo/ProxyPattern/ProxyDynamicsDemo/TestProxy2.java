package com.example.springbootdemo.simpleDemo.DesignpatternsDemo.ProxyPattern.ProxyDynamicsDemo;

import com.example.springbootdemo.simpleDemo.DesignpatternsDemo.ProxyPattern.ProxyStaticDemo.Picture;
import lombok.extern.slf4j.Slf4j;

import java.lang.reflect.Proxy;
import java.util.Arrays;


/**
 * @Author: YANGTAO
 * @Date: 2024/02/02 16:35
 * @Description:动态代理学习
 **/
@Slf4j
public class TestProxy2 {
    public static void main(String[] args) {
        //接口=实现类,创建了一个实例化的真实图像对象 RealPicture
        Picture realpicture = new RealPicture("picture.png2");
        //通过调用 Proxy.newProxyInstance() 方法，我们创建了一个代理对象 proxyPicture，
        //通过传递 realpicture.getClass().getInterfaces()
        //作为参数，获取 realpicture 对象所属类的接口数组，实现了 Picture接口，并将 PictureProxyHandler 作为参数传递给它。
        log.info(String.valueOf(realpicture.getClass().getClassLoader()));
        log.info(Arrays.toString(realpicture.getClass().getInterfaces()));
        Picture proxyPicture = (Picture) Proxy.newProxyInstance(realpicture.getClass().getClassLoader(), realpicture.getClass().getInterfaces(), new PictureProxyHandler(realpicture));
        //调用 proxyImage.display() 来触发动态代理的操作
        proxyPicture.display();
    }
}