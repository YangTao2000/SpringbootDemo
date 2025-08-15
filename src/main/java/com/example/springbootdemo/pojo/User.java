package com.example.springbootdemo.pojo;

import lombok.Data;

/**
 * @author 25619
 * @date 2024/6/23 12:58:24
 * @Description:
 */
@Data
public class User {

    int id;
    String userName;
    int userCode;
    String passwrod;
    String createTime;
    String phone;
    String email;
    boolean disable;
    String role;
    boolean frozen;
    String remake;

    public User(int id, String userName, int userCode, String passwrod, String createTime, String phone, String email, boolean disable, String role, boolean frozen, String remake) {
        this.id = id;
        this.userName = userName;
        this.userCode = userCode;
        this.passwrod = passwrod;
        this.createTime = createTime;
        this.phone = phone;
        this.email = email;
        this.disable = disable;
        this.role = role;
        this.frozen = frozen;
        this.remake = remake;
    }


}
