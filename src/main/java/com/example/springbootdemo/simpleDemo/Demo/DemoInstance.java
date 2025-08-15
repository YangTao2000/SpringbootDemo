package com.example.springbootdemo.simpleDemo.Demo;

import javax.swing.text.Segment;
import java.util.concurrent.ConcurrentHashMap;

public class DemoInstance {

    public static void main(String[] args) {

        ConcurrentHashMap concurrentHashMap=new ConcurrentHashMap();
        Segment segment=new Segment();

        concurrentHashMap.put("1",segment);

        System.out.println(concurrentHashMap.get("1"));

    }
}
