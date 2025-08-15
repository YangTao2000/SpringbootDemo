package com.example.springbootdemo.simpleDemo.AnnotationDemo;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/**
 * @author 25619
 * @date 2024/11/20 15:18:33
 * @Description:
 */
public class MyClass  {
    @MyCustomAnnotation(value = "Hello, World!")
    public void myMethod() {
        // 方法实现
    }
}
