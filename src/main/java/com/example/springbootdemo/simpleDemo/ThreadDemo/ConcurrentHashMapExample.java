package com.example.springbootdemo.simpleDemo.ThreadDemo;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;

/**
 * @author 25619
 * @date 2024/11/11 15:26:41
 * @Description:concurrentHashmap在多线程的应用
 */

public class ConcurrentHashMapExample {
    private static ConcurrentHashMap<Integer, Integer> map = new ConcurrentHashMap<>();

    public static void main(String[] args) throws InterruptedException {
        int threads = 10;
        CountDownLatch startLatch = new CountDownLatch(1);
        CountDownLatch endLatch = new CountDownLatch(threads);

        for (int i = 0; i < threads; i++) {
            int finalI = i;
            Thread thread = new Thread(() -> {
                try {
                    startLatch.await();
                    System.out.println(finalI );
                    map.put(finalI, finalI);
                    System.out.println(map);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    endLatch.countDown();
                }
            });
            thread.start();
        }

        long start = System.nanoTime();
        startLatch.countDown();
        endLatch.await();
        long end = System.nanoTime();

        System.out.println("ConcurrentHashMap operations took: " + (end - start) + " nanoseconds");
        System.out.println("Map size: " + map.size());
        System.out.println(map);
    }
}