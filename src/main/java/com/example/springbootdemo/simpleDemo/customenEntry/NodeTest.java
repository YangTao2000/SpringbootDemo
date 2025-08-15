package com.example.springbootdemo.simpleDemo.customenEntry;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * @author 25619
 * @date 2025/3/3 16:21:54
 * @Description:自定义链表
 */
public class NodeTest {


    public static void main(String[] args) {

        Node node=new Node();
        Node node2=new Node();
        node.setKey("1");
        node.setValue("2");
        node2.setNode(node);

        HashMap hashMap=new HashMap();
//        hashMap.put()

        ArrayList arrayList=new ArrayList();

    }

}
