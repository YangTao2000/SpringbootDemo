package com.example.springbootdemo.simpleDemo.JavaReflection;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/**
 * @Author: YANGTAO
 * @Date: 2024/01/03 16:25
 * @Description:反射学习
 **/

public class ReflectionDemo {


    public static void main(String[] args) {
        //调用某个对象的getClass（）方法
        Person p = new Student();
        Class clazz = p.getClass();
        //调用某个类的class属性来获取对应的Class对象；
        Class clazz2 = Person.class;
        //使用Class类中的forname（）静态方法（最安全和最稳定）
        try {
            Class clazz3 = Class.forName("com.example.springbootdemo.simpleDemo.JavaReflection.Person");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

//  获取当前类的方法；
        Method[] methods = clazz.getDeclaredMethods();

        System.out.println(methods);
//  获取所有成员属性信息；
        Field[] fields = clazz.getDeclaredFields();
        System.out.println(fields);
//  获取所有构造方法；
        Constructor[] constructors = clazz.getDeclaredConstructors();
        System.out.println(constructors);


        try {
            Object person = clazz.newInstance();

        } catch (InstantiationException e) {
            throw new RuntimeException(e);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }


}
