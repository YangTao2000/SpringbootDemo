package com.example.springbootdemo.simpleDemo.ThreadPoolDemo;

/**
 * @author 25619
 * @date 2024/6/6 21:58:24
 * @Description:
 */
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.Executors;

public class ThreadPoolExecutorExample {
    public static void main(String[] args) {
        // 创建一个固定大小的线程池
        ThreadPoolExecutor executor = new CustomThreadPoolExecutor().CustomThreadPoolExecutor();

        // 提交任务到线程池执行
        executor.execute(new RunnableTask());
        executor.execute(new RunnableTask());
        executor.execute(()->{
            System.out.println('1');
        });

        // 关闭线程池，以优雅的方式
        executor.shutdown();
    }

    static class RunnableTask implements Runnable {
        @Override
        public void run() {
            // 任务逻辑
            System.out.println("Task executed on thread: " + Thread.currentThread().getName());
        }
    }
}