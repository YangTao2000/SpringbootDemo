package com.example.springbootdemo.initStart.beanPostProcesser;

import org.springframework.beans.factory.config.BeanPostProcessor;

/**
 * @author 25619
 * @date 2024/11/29 15:59:35
 * @Description:实现bean创建过程的beanpostprocesser的前置后置
 */

import org.springframework.beans.BeansException;
import org.springframework.stereotype.Component;

@Component
public class MyBeanPostProcessor implements BeanPostProcessor {

    @Override
    public Object postProcessBeforeInitialization(Object bean, String beanName) throws BeansException {
        // 在这里编写你的逻辑
//        System.out.println("Before initialization: " + beanName);
        return bean;  // 你可以在这里返回一个代理对象来替代原始bean
    }

    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
        // 在这里编写你的逻辑
//        System.out.println("After initialization: " + beanName);
        return bean;






    }
}