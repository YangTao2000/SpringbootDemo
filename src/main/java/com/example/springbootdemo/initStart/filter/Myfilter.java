package com.example.springbootdemo.initStart.filter;

import jakarta.servlet.*;
import org.springframework.stereotype.Component;


import java.io.IOException;

/**
 * @Author: YANGTAO
 * @Date: 2024/01/04 15:26
 * @Description:
 * 1、在启动类添加注解@ServletComponentScan ，让 Spring 可以扫描到。
 * 2、通过 @WebFilter 注解，将类声明为 Bean 过滤器类。此时可以指定要拦截的url , 但是不能指定过滤器执行顺序。
 * 3、使用@Component注解后，可以通过@Order注解（属性指定数字越小表示优先级越高）或者Ordered接口来控制执行顺序。
 **/

@Component
public class Myfilter implements Filter {

    /**
     * init() ：该方法在tomcat容器启动初始化过滤器时被调用，它在 Filter 的整个生命周期只会被调用一次。
     * doFilter() ：容器中的每一次请求都会调用该方法， FilterChain(放行) 用来调用下一个过滤器 Filter。
     * destroy()： 当容器销毁过滤器实例时调用该方法，在方法中销毁或关闭资源，在过滤器 Filter 的整个生命周期也只会被调用一次。
     */


    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        System.out.println("Filter 前置");
        Filter.super.init(filterConfig);
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        System.out.println("Filter 处理中");
        chain.doFilter(request,response);

    }


    @Override
    public void destroy() {
        Filter.super.destroy();
        System.out.println("Filter 后置");
    }
}
