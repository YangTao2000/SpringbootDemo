package com.example.springbootdemo.simpleDemo.beanDemo;

import com.example.springbootdemo.simpleDemo.Demo.Animal;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * @author 25619
 * @date 2024/11/12 16:56:00
 * @Description: XML配置自动装配，autowire=
 * no– 缺省情况下，⾃动配置是通过“ref”属性⼿动设定 。
 * byname-根据bean的属性名称进⾏⾃动装配。
 * bytype-根据bean的类型进⾏⾃动装配。
 * constructorr-类似byType，不过是应⽤于构造器的参数。如果⼀个bean与构造器参数的类型形
 * 同，则进⾏⾃动装配，否则导致异常。
 * autodetectt-如果有默认的构造器，则通过constructor⽅式进⾏⾃动装配，否则使⽤byType⽅式进
 * ⾏⾃动装配。
 */
public class test {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");

        People people = context.getBean("people", People.class);
        Cat cat=context.getBean("Cat",Cat.class);
        people.getDog().shout();
        people.getCat().shout();
    }
}
