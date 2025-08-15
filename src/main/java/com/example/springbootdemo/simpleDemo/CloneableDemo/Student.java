package com.example.springbootdemo.simpleDemo.CloneableDemo;

import lombok.Data;

/**
 * @author 25619
 * @date 2024/11/27 14:29:44
 * @Description:深拷贝需重写clone方法，Studen的name，age符合深拷贝，但是Car没有重写clone方法，所以需要重写car的clone方法。
 */

@Data
public class Student implements Cloneable{
    String name;

    int age;

    Car car;

    public Student(String name, int age, Car car){
        this.age=age;
        this.name=name;
        this.car=car;
    }

    @Override
    public Student clone(){
        Student student=null;
        try {
            student =(Student) super.clone();
            if (car != null) {
                student.setCar(car.clone());
            }
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
        return student;
    }

}
