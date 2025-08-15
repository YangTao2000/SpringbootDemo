package com.example.springbootdemo.simpleDemo.Demo;

public class Demo1 implements Script {
    public static String name;

    public int age;

    Demo1(String name,int age){
        this.age=age;
        this.name=name;
    }


    @Override
    public String creatTalk() {
        return "name";
    }
}

