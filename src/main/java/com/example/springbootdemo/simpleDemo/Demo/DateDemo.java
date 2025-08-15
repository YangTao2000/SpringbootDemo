package com.example.springbootdemo.simpleDemo.Demo;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * @Author: YANGTAO
 * @Date: 2023/12/15 11:16
 * @Description:获取指定时间的毫秒数
 **/

public class DateDemo {
    public static void main(String[] args) throws ParseException {
        DateFormat dateFormat=new SimpleDateFormat("yy-MM-dd HH:mm:ss");
        DateFormat dayFormat=new SimpleDateFormat("HH:mm:ss");
        Date curDate =null;


        SimpleDateFormat simpleDateFormat=new SimpleDateFormat("yyyy-MM-dd");
        dateFormat.parse("2023-01-02 23:00:00");
        simpleDateFormat.parse("2023-01-02");
        System.out.println(simpleDateFormat.format(new Date()));

        System.out.println(dateFormat.parse(simpleDateFormat.format(new Date())+" "+"23:00:00" ));
        System.out.println(dateFormat.format(new Date()));
        System.out.println(new Date().getTime());
        System.out.println(System.currentTimeMillis());
    }
}
