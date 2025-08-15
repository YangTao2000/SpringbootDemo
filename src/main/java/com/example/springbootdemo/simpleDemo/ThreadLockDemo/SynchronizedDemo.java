package com.example.springbootdemo.simpleDemo.ThreadLockDemo;

import com.example.springbootdemo.simpleDemo.ThreadPoolDemo.CustomThreadPoolExecutor;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/**
 * @author 25619
 * @date 2024/6/19 23:52:13
 * @Description:线程锁Synchronized
 * 对于普通同步方法，锁的是 当前实例对象
 * 对于静态同步方法，锁的是 当前类的 Class 对象
 * 对于同步方法块，锁的是 Synchronized 括号中的对象
 */
public class SynchronizedDemo {

    private  int count=20;
    //锁对象实例
    private  synchronized void method() {
        count--;
        System.out.println(count);
    }

    private static synchronized void method2() {
        System.out.println(Thread.currentThread().getName()+ ": 开始");
        try {
            // 睡眠
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println(Thread.currentThread().getName()+ ": 结束");
    }

    //锁静态代码块
    Object object=new Object();
    private void method3() {
        synchronized (object){
            count--;
            System.out.println(count);
        }
    }
    public static void main(String[] args) {
        ThreadPoolExecutor executor=new ThreadPoolExecutor(2,5, 10,TimeUnit.SECONDS, new LinkedBlockingQueue<>(10), new ThreadPoolExecutor.CallerRunsPolicy() );

        SynchronizedDemo synchronizedDemo=new SynchronizedDemo();
        // 提交任务
        for (int i = 0; i < 20; i++) {
            executor.execute(() -> {
                System.out.println("任务正在执行：" + Thread.currentThread().getName());
                try {
                    Thread.sleep(1000);
                    synchronizedDemo.method3();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            });
        }

        // 关闭线程池
        executor.shutdown();
    }

}
