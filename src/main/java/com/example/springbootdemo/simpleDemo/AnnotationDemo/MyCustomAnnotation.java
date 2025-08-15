package com.example.springbootdemo.simpleDemo.AnnotationDemo;

/**
 * @author 25619
 * @date 2024/11/20 15:09:48
 * @Description:自定义注解
 */

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
//@Retention
//RetentionPolicy.SOURCE : 注解只保留在源文件，当Java文件编译成class文件的时候，注解被遗弃(.java文件)
//RetentionPolicy.CLASS :注解被保留到class文件，但jvm加载class文件时候被遗弃，这是默认的生命周期(.class文件)
//RetentionPolicy.RUNTIME: 注解不仅被保存到class文件中，jvm加载class文件之后，仍然存在(内存中的字节码)

//@Target
//ElementType.ANNOTATION_TYPE - 标记的注解可以应用于注解类型。
//ElementType.CONSTRUCTOR - 标记的注解可以应用于构造函数。
//ElementType.FIELD - 标记的注解可以应用于字段或属性。
//ElementType.LOCAL_VARIABLE - 标记的注解可以应用于局部变量。
//ElementType.METHOD - 标记的注解可以应用于方法。
//ElementType.PACKAGE - 标记的注解可以应用于包声明。
//ElementType.PARAMETER - 标记的注解可以应用于方法的参数。
//ElementType.TYPE - 标记的注解可以应用于类的任何元素。

//@Documented
//指定注解会被JavaDoc工具提取成文档。默认情况下，JavaDoc是不包括文档的


//@Inherited（JDK8 引入）
//表示该注解会被子类继承，注意，仅针对类，成员属性、方法并不受此注释的影响。


//@Repeatable（JDK8 引入）
//表示注解可以重复使用，为了解决同一个注解不能重复在同一类/方法/属性上使用的问题。










@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface MyCustomAnnotation {
    String value() default "default";
}