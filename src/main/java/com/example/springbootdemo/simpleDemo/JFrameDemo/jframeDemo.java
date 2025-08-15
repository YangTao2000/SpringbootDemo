package com.example.springbootdemo.simpleDemo.JFrameDemo;

import javax.swing.*;
import java.awt.*;

/**
 * @Author: YANGTAO
 * @Date: 2024/01/02 16:01
 * @Description: GUI学习
 **/

public class jframeDemo {


    public static void main(String[] args) {
        JFrame frame=new JFrame();
        frame.setSize(1680,1680);
        frame.setTitle("Frame");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JButton jButton=new JButton("Click");
        jButton.setSize(20,40);
        JCheckBox jCheckBox=new JCheckBox("checkbox");
        frame.add(jCheckBox);
        frame.add(jButton);

//    frame.add(jB/utton);
    frame.setVisible(true);
    }



}
