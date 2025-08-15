package com.example.springbootdemo.simpleDemo.DesignpatternsDemo.ProxyPattern.ProxyCglibDemo;

import org.springframework.cglib.proxy.Enhancer;

/**
 * @author 25619
 * @date 2024/11/27 15:16:25
 * @Description:spring中代理cglib的使用
 */
public class CglibProxyTest {
    public static void main(String[] args) {
        Enhancer enhancer = new Enhancer();
        enhancer.setSuperclass(Coder.class);
        enhancer.setCallback(new AttendanceMethodInterceptor());
        // 创建代理对象
        Object object = enhancer.create();

        Coder coder = (Coder) object;
        coder.work();
    }
}
