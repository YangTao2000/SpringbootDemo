package com.example.springbootdemo.config;

/**
 * @author 25619
 * @date 2024/12/5 17:03:36
 * @Description:
 */
public class UserBuilder {
    int id;
    String userName;
    int userCode;
    String passwrod;
    String createTime;
    int phone;
    String email;
    boolean disable;
    String role;
    boolean frozen;
    String remake;

    private void idBuilder(int id){
        this.id=id;
    }

}
