package com.example.springbootdemo.simpleDemo.ThreadDemo;

/**
 * @Author: YANGTAO
 * @Date: 2024/01/03 09:22
 * @Description:synchronized测试学习
 **/

public class ThreadSynchronizedDemo {


    public static void main(String[] args) {
        Object tip = true;


        Thread td1 = new Thread(new Runnable() {
            @Override
            public void run() {
                synchronized (tip) {
                    int count = 1;
                    while (true) {

                        try {
                            Thread.sleep(1000);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                        System.out.println(count);
                        count++;
                        if (count == 10)
                            break;
                    }
                }
            }
        });
        Thread td2 = new Thread(new Runnable() {
            @Override
            public void run() {
                synchronized (tip) {
                    int count = 1;
                    while (true) {
                        try {
                            Thread.sleep(1000);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                        System.out.println("2");
                        count++;
                        if (count == 10)
                            break;
                    }
                }
            }
        });

//        前者为将锁加在对象上
//        td1.start();
//        td2.start();


        Thread td3 = new Thread(new Runnable() {
            @Override
            public void run() {
                int count = 0;
                while (true) {
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    show(3);
                    count++;
                    if (count == 5)
                    break;
                }
            }
        });
        Thread td4 = new Thread(new Runnable() {
            @Override
            public void run() {
                int count = 0;
                while (true) {
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    show(4);
                    count++;
                    if (count == 5)
                    break;
                }
            }
        });
        td3.start();
        td4.start();


    }


    public static synchronized void show(int count) {
        System.out.println(count);
    }

}
