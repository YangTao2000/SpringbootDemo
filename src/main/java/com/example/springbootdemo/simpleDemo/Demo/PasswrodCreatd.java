package com.example.springbootdemo.simpleDemo.Demo;

import java.security.SecureRandom;
import java.util.regex.Pattern;

/**
 * @Author: YourName
 * @Date: 2023/12/04 11:37
 * @Description:生成密码大写、小写、字母、特殊字符的密码；
 **/

public class PasswrodCreatd {

    public static final String passwordrule = "^(?=.*?[A-Z])(?=.*?[a-z])(?=.*?[0-9])(?=.*?[#?!@$%^&*-]).{8,}$";

    public static void main(String[] args) {
        SecureRandom random = new SecureRandom();
        String uppercaseLetters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String lowercaseLetters = "abcdefghijklmnopqrstuvwxyz";
        String numbers = "0123456789";
        String specialCharacters = "#?!@$%^&*-";
        String specialCharacters1 = "!@#$%^&*()_+-=[]{}|;':<>?,./";

        String characterSet = uppercaseLetters + lowercaseLetters + numbers + specialCharacters;
        StringBuilder passwordBuilder = new StringBuilder();
        String password = "";
        int length = 10; // 密码长度
        while (true) {
            for (int i = 0; i < length; i++) {
                int randomIndex = random.nextInt(characterSet.length());
                char randomChar = characterSet.charAt(randomIndex);
                passwordBuilder.append(randomChar);
            }
            password = passwordBuilder.toString();
            if (Pattern.compile(passwordrule).matcher(password).matches()) {
                break;
            }
            passwordBuilder.setLength(0);
        }

        byte[] bytes = password.getBytes();
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("%02X", b));
        }
        String passwordHex = sb.toString();
        System.out.println("生成的密码为：" + password);
        System.out.println("生成的密码HEX码为：" + passwordHex);
    }
}

