package com.example.springbootdemo.simpleDemo.ThreadPoolDemo;

import java.util.Random;
import java.util.concurrent.*;


/**
 * @author 25619
 * @date 2024/12/2 16:52:19
 * @Description:
 * 特点与原理：
 * newFixedThreadPool创建的是一个固定大小的线程池，核心线程数和最大线程数相等。
 * 设置了明确的线程数量，一旦创建就不会再增加或减少。
 * 配合有界任务队列（通常默认是LinkedBlockingQueue），当线程数量达到上限时，新提交的任务将会被放入队列中等待执行。
 * 如果线程池中的所有线程都处于活动状态，新提交的任务将在队列中等待，直到有线程空闲出来。
 * 适用场景：
 * 资源有限或者系统对资源消耗有严格要求的情况下，例如数据库连接池大小固定。
 * 需要控制并发数，防止过多的线程导致系统负载过重。
 */

public  class FixedThreadPoll {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        // 创建线程工厂
        ThreadFactory threadFactory = r -> {
            // ！！！！！！！一定要注意：要把任务Runnable设置给新创建的线程
            Thread thread = new Thread(r);
            // 设置线程的命名规则
            thread.setName("我的线程：" + r.hashCode());
            // 设置线程的优先级
            thread.setPriority(Thread.MAX_PRIORITY);
            return thread;
        };
        ExecutorService es = Executors.newFixedThreadPool(2, threadFactory);
        // 参数是接口类，所以lambda的()->{}在括号里面，上面的r->{}是直接一个类，并不是作为入参
        Future<Integer> result = es.submit(() -> {
            int num = new Random().nextInt(10);
            System.out.println("线程优先级" + Thread.currentThread().getPriority() + ", 随机数：" + num);
            return num;
        });
        // 打印线程池返回结果
        System.out.println("返回结果：" + result.get());
    }
}
