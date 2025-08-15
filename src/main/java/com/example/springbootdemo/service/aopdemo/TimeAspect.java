package com.example.springbootdemo.service.aopdemo;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

/**
 * @author 25619
 * @date 2024/12/2 16:52:19
 * @Description: Aop例子
 */
@Slf4j // 日志
@Component // 将当前类交给spring管理
@Aspect // 声明这是一个AOP类
public class TimeAspect {

    @Around("execution(* com.example.springbootdemo.controller.UserController.aopTest())")
    // @Around：表示这是一个环绕通知。
    // "execution(* com.example.service.*.*(..))"：切入点表达式，它定义了哪些方法会被这个环绕通知所拦截。这个后面会详细讲解。
    // execution(* ...)：表示拦截执行的方法。
    // * com.example.service.*.*(..)：表示拦截 com.example.service 包下所有类的所有方法（* 表示任意字符的通配符）。
    // ..：表示方法可以有任意数量和类型的参数。
    public Object recordTime(ProceedingJoinPoint joinPoint) throws Throwable {
        // ProceedingJoinPoint是 Spring AOP 中的一个接口，在使用环绕通知时需要
        // 它继承自 JoinPoint 接口，并添加了 proceed() 方法。
        // 这个方法是 AOP 代理链执行的关键部分，它允许你在切面中执行自定义逻辑后继续执行原始方法。

        // 1. 记录开始时间
        long start = System.currentTimeMillis();

        // 2. 调用原始方法
        Object result = joinPoint.proceed(); // 执行被通知的方法。如果不调用 proceed()，被通知的方法将不会执行。

        // 3. 记录结束时间，计算耗时
        long end = System.currentTimeMillis();

        // getSignature()：返回当前连接点的签名。
        log.info(joinPoint.getSignature()+"方法执行耗时：{}ms",end - start);

        return result;
    }
}
