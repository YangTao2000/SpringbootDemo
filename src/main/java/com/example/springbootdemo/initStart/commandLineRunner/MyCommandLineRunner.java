package com.example.springbootdemo.initStart.commandLineRunner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/**
 * @Author: YANGTAO
 * @Date: 2024/01/04 15:43
 * @Description:在容器启动成功后的最后一步回调（类似开机自启动）
 * 写一个类，实现CommandLineRunner接口，将该类注入到Spring容器中；
 * 可以通过@Order注解（属性指定数字越小表示优先级越高）或者Ordered接口来控制执行顺序。
 **/
@Order(1)
@Component
public class MyCommandLineRunner implements CommandLineRunner {
    @Override
    public void run(String... args) throws Exception {
        System.out.println("在MyInitStart5中添加初始下方法");
    }
}
