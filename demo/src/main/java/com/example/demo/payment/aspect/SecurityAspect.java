package com.example.demo.payment.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    // Before Advice
    @Before("execution(* com.example.demo.service.PaymentComponent.payment(..))")
    public void beforePayment() {
        System.out.println("Security Check Before Payment");
    }

    // After Advice
    @After("execution(* com.example.demo.service.PaymentComponent.validateCC(..))")
    public void afterValidation() {
        System.out.println("Security Log After Validation");
    }

    // Around Advice
    @Around("execution(* com.example.demo.service.PaymentComponent.process(..))")
    public Object aroundProcess(ProceedingJoinPoint joinPoint) throws Throwable {

        System.out.println("Before Process Method");

        Object result = joinPoint.proceed();

        System.out.println("After Process Method");

        return result;
    }
}