package com.example.springbootdemo.simpleDemo.ThreadDemo;

/**
 * @Author: YANGTAO
 * @Date: 2024/01/03 11:03
 * @Description:
 **/

public class ThreadVolatileDemo {
    private static ThreadLocal<String> threadLocal=new ThreadLocal<>();
    public static void main(String[] args) {
        MyThread myThread=new MyThread();
    Thread td1=new Thread(new Runnable() {
        @Override
        public void run() {
//            for (int i = 0; i < 10; i++) {
                System.out.println(myThread.count);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                myThread.change();
                System.out.println(myThread.count);
//            }
        }
    });

    Thread td2=new Thread(new Runnable() {
        @Override
        public void run() {
            System.out.println(myThread.count);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            myThread.change();
            System.out.println(myThread.count);
        }
    });
    td1.start();

    td2.start();

    }
}
