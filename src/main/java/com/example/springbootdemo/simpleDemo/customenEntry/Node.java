package com.example.springbootdemo.simpleDemo.customenEntry;

/**
 * @author 25619
 * @date 2025/3/3 16:21:06
 * @Description:
 */
public class Node {
    String Key;

    String Value;

    Node node;

    public String getKey() {
        return Key;
    }

    public void setKey(String key) {
        Key = key;
    }

    public String getValue() {
        return Value;
    }

    public void setValue(String value) {
        Value = value;
    }

    public Node getNode() {
        return node;
    }

    public void setNode(Node node) {
        this.node = node;
    }
}
