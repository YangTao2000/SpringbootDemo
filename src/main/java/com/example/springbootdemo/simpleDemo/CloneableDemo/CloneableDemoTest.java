package com.example.springbootdemo.simpleDemo.CloneableDemo;

/**
 * @author 25619
 * @date 2024/11/27 14:41:24
 * @Description:
 */
public class CloneableDemoTest {
    public static void main(String[] args) {
        Car car=new Car("b",12);
        Student student=new Student("a",18,car);
        System.out.println(student);
        Student s2=student.clone();
        s2.setAge(16);
        car.setPrice(17);
        System.out.println(student);
        System.out.println(s2);
    }
}
