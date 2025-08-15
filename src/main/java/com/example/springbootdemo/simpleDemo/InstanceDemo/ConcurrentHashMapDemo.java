package com.example.springbootdemo.simpleDemo.InstanceDemo;

import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @Author: YourName
 * @Date: 2023/12/04 11:37
 * @Description:ConcurrentHashMap学习
 **/

public class ConcurrentHashMapDemo {

    public static void main(String[] args) {

        {
            try {
                ConcurrentHashMap<String,Object> cchm=new ConcurrentHashMap<>();
                cchm.put("1","2");
                cchm.put("3","4");

                System.out.println(cchm.get("3"));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }


}
