package com.example.springbootdemo.simpleDemo.ThreadPoolDemo;


import java.util.concurrent.*;

/**
 * @author 25619
 * @date 2024/6/6 21:47:52
 * @Description: 自定义线程池
 */
public class CustomThreadPoolExecutor{

    public ThreadPoolExecutor CustomThreadPoolExecutor(){
        return new ThreadPoolExecutor(2,5, 10,TimeUnit.SECONDS, new LinkedBlockingQueue<>(10), new ThreadPoolExecutor.CallerRunsPolicy() );
    }

    int corePoolSize=10; // 核心线程数
    int maximumPoolSize;// 最大线程数
    long keepAliveTime; // 空闲时间10秒
    TimeUnit unit;// 空闲单位
    LinkedBlockingQueue<Runnable> workQueue; // 任务队列最多容纳10个任务
    RejectedExecutionHandler handler; // 拒绝策略
/** ‌ AbortPolicy‌：这是默认的拒绝策略。当任务无法执行时，线程池会丢弃该任务并抛出RejectedExecutionException异常。
 *  ‌ CallerRunsPolicy‌：如果任务无法执行，该任务会被提交给调用者线程执行。如果调用者线程也在执行任务，则会创建一个新的线程来执行被拒绝的任务。
 *  ‌ DiscardPolicy‌：当任务无法执行时，线程池会直接丢弃该任务，不会抛出异常。
 *  ‌ DiscardOldestPolicy‌：当任务无法执行时，线程池会丢弃队列中等待时间最长的任务，然后尝试重新执行当前任务。
 */


    private int count=20;
    private  void method() {
        count--;
        System.out.println(count);
    }


        public static void main(String[] args) {

            // 创建自定义线程池
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(
                    2, // 核心线程数
                    3, // 最大线程数
                    10, // 空闲时间10秒
                    TimeUnit.SECONDS,
                    new LinkedBlockingQueue<>(10), // 任务队列最多容纳10个任务
                    new ThreadPoolExecutor.CallerRunsPolicy() // 拒绝策略：由提交任务的线程处理
            );

            CustomThreadPoolExecutor customThreadPoolExecutor=new CustomThreadPoolExecutor();
            // 提交任务
            for (int i = 0; i < 20; i++) {
                threadPoolExecutor.execute(() -> {
                    System.out.println("任务正在执行：" + Thread.currentThread().getName());
                    try {
                        Thread.sleep(1000);
                        customThreadPoolExecutor.method();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                });
            }

            // 关闭线程池
            threadPoolExecutor.shutdown();
        }



    }


