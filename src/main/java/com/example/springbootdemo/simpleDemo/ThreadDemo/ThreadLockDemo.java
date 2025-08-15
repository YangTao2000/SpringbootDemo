package com.example.springbootdemo.simpleDemo.ThreadDemo;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/**
 * @Author: YANGTAO
 * @Date: 2024/01/03 15:34
 * @Description:
 **/

public class ThreadLockDemo {

    public static void main(String[] args) {
        Lock lock = new ReentrantLock();


        new Thread(() -> {
            try {
                lock.lock();
            } finally {
                lock.unlock();
            }

        }).start();
    }

}
