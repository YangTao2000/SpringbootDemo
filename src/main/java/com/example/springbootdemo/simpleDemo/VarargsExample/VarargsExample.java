package com.example.springbootdemo.simpleDemo.VarargsExample;

/**
 * @author 25619
 * @date 2025/3/3 16:38:15
 * @Description:不定参实现
 */
public class VarargsExample {
    public static void main(String[] args) {
        printNumbers(1, 2, 3, 4, 5);
        printNumbers(); // 也可以调用没有参数的版本
    }

    // 使用可变参数
    public static void printNumbers(int... numbers) {
        for (int number : numbers) {
            System.out.println(number);
        }
    }
}