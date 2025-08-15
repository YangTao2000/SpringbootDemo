package com.example.springbootdemo.simpleDemo.AnnotationDemo;

/**
 * @author 25619
 * @date 2024/11/20 16:05:37
 * @Description:
 */
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.List;

public class AnnotationReader {
    public static void main(String[] args) {
        try {
            Method method = MyClass.class.getMethod("myMethod");
            try {
                Class  list=Class.forName("com.example.springbootdemo.simpleDemo.AnnotationDemo.MyClass");
                Annotation[] annotations=list.getAnnotations();
                System.out.println(annotations);
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            }
            if (method.isAnnotationPresent(MyCustomAnnotation.class)) {
                MyCustomAnnotation annotation = method.getAnnotation(MyCustomAnnotation.class);
                System.out.println("Annotation value: " + annotation.value());
            }
        } catch (NoSuchMethodException e) {
            e.printStackTrace();
        }
    }
}