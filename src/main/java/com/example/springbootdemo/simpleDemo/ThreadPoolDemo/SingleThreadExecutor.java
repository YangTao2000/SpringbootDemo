package com.example.springbootdemo.simpleDemo.ThreadPoolDemo;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


/**
 * @author 25619
 * @date 2024/12/2 16:52:19
 * @Description:特点与原理：
 * 特点与原理：
 * newSingleThreadExecutor创建的线程池只有一个工作线程。
 * 提交到此线程池的任务将按照FIFO（先进先出）顺序执行，确保所有任务在一个线程上按序完成。
 * 即使有多个任务提交，也不会同时执行，而是排队等待当前任务完成后才开始下一个任务。
 * 适用场景：
 * 应用场景是对任务执行顺序有严格要求的环境，保证任务间串行执行。
 * 用于维护应用中某个组件的单一访问点，比如日志文件写入、GUI事件队列处理等。
 */

public  class SingleThreadExecutor {
    public static void main(String[] args) {
        ExecutorService es = Executors.newSingleThreadExecutor();
        for (int i = 0; i < 5; i++) {
            es.submit(() -> System.out.println("线程名：" + Thread.currentThread().getName()));
            es.execute(new Runnable() {
                @Override
                public void run() {

                }
            });
        }
    }
}

