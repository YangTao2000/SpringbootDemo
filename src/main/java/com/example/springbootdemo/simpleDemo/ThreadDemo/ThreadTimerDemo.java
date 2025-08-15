package com.example.springbootdemo.simpleDemo.ThreadDemo;

import java.util.Timer;
import java.util.TimerTask;

/**
 * @Author: YANGTAO
 * @Date: 2023/12/21 10:35
 * @Description:
 **/

public class ThreadTimerDemo {
    public static void main(String[] args) {
        TimerTask timerTask=new TimerTask() {
            @Override
            public void run() {
                System.out.println("3");
            }
        };

        Timer timer=new Timer();
        long delay=0;
        long intevalPeriod=1000;
        timer.scheduleAtFixedRate(timerTask,delay,intevalPeriod);
    }
}
