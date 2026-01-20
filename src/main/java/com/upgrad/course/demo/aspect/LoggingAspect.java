package com.upgrad.course.demo.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

import javax.sql.rowset.Joinable;

@Component
@Aspect
public class LoggingAspect {
    @After("execution(* com.upgrad.course.demo..*(..))")
    public void adviceAfter(JoinPoint joinPoint){
        MethodSignature methodSignature = (MethodSignature) joinPoint.getSignature();
        String methodName = methodSignature.getName();
        System.out.println("Exiting the method "+ methodName);
    }
    @Before("execution(* com.upgrad.course.demo..*(..))")
    public void adviceBefore(JoinPoint joinPoint){
        MethodSignature methodSignature = (MethodSignature) joinPoint.getSignature();
        String className = methodSignature.getDeclaringType().getSimpleName();
        String methodName = methodSignature.getName();
        System.out.println("Inside class " + className);
        System.out.println("Entering the method " + methodName);
    }
}
