package com.example.springbootdemo.simpleDemo.ThreadDemo;

import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/**
 * @Author: YANGTAO
 * @Date: 2023/12/21 10:21
 * @Description:
 **/

public class ThreadDemo {


    public static void main(String[] args) {
        Runnable rb1 = new Runnable() {
            @Override
            public void run() {
                int count = 0;
                while (true) {

                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    System.out.println("1" + count);
                    count++;
                    if (count == 20)
                        break;
                }
            }
        };
        final Object lock = new Object();
        Runnable rb2 = new Runnable() {
            @Override
            public void run()  {
                int count = 0;
                while (true) {
                    try {
                        Thread.sleep(50000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    System.out.println("1" + count);
                    count++;
                    if (count == 20)
                        break;
                }
            }
        };

        Callable callable=new Callable() {
            @Override
            public Object call() throws Exception {
                return "null";
            }
        };

        try {
            Object future=  callable.call();
            System.out.println(future);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        Thread thread1 = new Thread(rb1);
//        Thread thread2 = new Thread(rb2);
        thread1.start();
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        thread1.interrupt();
        System.out.println("线程结束");



    }


}
