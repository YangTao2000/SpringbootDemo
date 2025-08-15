package com.example.springbootdemo.simpleDemo.ThreadPoolDemo;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * @author 25619
 * @date 2024/12/2 16:52:19
 * @Description: 特点与原理：
 * newCachedThreadPool创建的线程池会根据需要创建新的线程，并且可以灵活地回收空闲线程。
 * 线程池的核心线程数为0，最大线程数为Integer.MAX_VALUE，即理论上没有限制。
 * 使用SynchronousQueue作为任务队列，这是一个无界但不存储元素的队列，每个插入操作必须等待另一个线程的移除操作，因此当提交新任务时，若没有空闲线程可用，则会创建新的线程执行任务。
 * 当线程空闲超过60秒后会被终止并从线程池中移除，从而达到动态调整线程数量的目的。
 * 适用场景：
 * 执行大量短生命周期的任务，且任务的执行时间远小于线程创建销毁的时间开销。
 * 对于并发执行的数量需求不确定，适合处理突发性的高并发请求。
 */

public  class CachedThreadPool {
    public static void main(String[] args) {
        // 创建线程池
        ExecutorService es = Executors.newCachedThreadPool();
        for (int i = 0; i < 3; i++) {
            int finalI = i;
            es.submit(() -> System.out.println("i : " + finalI + "|线程名称：" + Thread.currentThread().getName()));
        }
    }
}
