package com.example.springbootdemo.simpleDemo.ThreadPoolDemo;

import java.time.LocalDateTime;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * @author 25619
 * @date 2024/12/2 16:52:19
 * @Description:特点与原理：
 * newScheduledThreadPool创建的线程池主要用于执行定时任务和具有固定延迟的任务。
 * 核心线程数可自定义，非核心线程闲置时会被回收，但不会低于核心线程数。
 * 支持延迟或定期执行Runnable或Callable任务，提供了schedule()和scheduleAtFixedRate()等方法来安排任务执行。
 * 适用场景：
 * 定时任务调度，如每隔一定时间执行一次清理、统计或者其他后台服务的操作。
 * 周期性任务执行，如心跳检测、数据同步等。
 */



public  class ScheduledThreadPool1 {
    public static void main(String[] args) {

        ScheduledExecutorService ses = Executors.newScheduledThreadPool(3);
        System.out.println("添加任务的时间：" + LocalDateTime.now());
        ses.schedule(() -> System.out.println("执行子任务：" + LocalDateTime.now()), 3, TimeUnit.SECONDS);
    }
}
