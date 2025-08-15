package com.example.springbootdemo.simpleDemo.Demo;

import java.util.concurrent.ConcurrentHashMap;

/**
 * @Author: YANGTAO
 * @Date: 2024/01/31 11:10
 * @Description:
 **/

public class ConcurrentHashMapDemo {
    public static void main(String[] args) {
        ConcurrentHashMap<String,Object> concurrentHashMap=new ConcurrentHashMap<>();
        concurrentHashMap.put("a","1");
        System.out.println(concurrentHashMap.get("a"));
    }
}
