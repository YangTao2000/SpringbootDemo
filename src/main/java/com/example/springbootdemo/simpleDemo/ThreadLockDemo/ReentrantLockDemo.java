package com.example.springbootdemo.simpleDemo.ThreadLockDemo;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

/**
 * @author 25619
 * @date 2024/6/20 22:14:23
 * @Description:
 */
public class ReentrantLockDemo {

    ReentrantLock reentrantLock =new ReentrantLock();
    private  int count=20;
    private   void method() {
        try {
            reentrantLock.lock();
            count--;
            System.out.println(count);
        }finally {
            reentrantLock.unlock();
        }
    }
    public static void main(String[] args) {
        ThreadPoolExecutor executor=new ThreadPoolExecutor(2,5, 10, TimeUnit.SECONDS, new LinkedBlockingQueue<>(20), new ThreadPoolExecutor.CallerRunsPolicy() );

        ReentrantLockDemo reentranLockDemo=new ReentrantLockDemo();

        //原子性操作
        AtomicInteger atomicInteger=new AtomicInteger(20);
        // 提交任务
        for (int i = 0; i < atomicInteger.get(); i++) {
            executor.execute(() -> {
                System.out.println("任务正在执行：" + Thread.currentThread().getName()+atomicInteger.get());
                try {
                    Thread.sleep(1000);
                    reentranLockDemo.method();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            });
        }

        // 关闭线程池
        executor.shutdown();
    }
}
