package com.example.springbootdemo.simpleDemo.JavaReflection;

/**
 * @Author: YANGTAO
 * @Date: 2024/01/03 16:25
 * @Description:
 **/

public class Student extends Person{
    String name;

    int age;
     Student(String name,int age){
        this.name=name;
        this.age=age;
    }
    Student(){}



    public void Study(){
        System.out.println("I Can Study");
    }

}
