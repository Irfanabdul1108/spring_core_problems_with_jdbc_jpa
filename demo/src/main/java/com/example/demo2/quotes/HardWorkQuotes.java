package com.example.demo2.quotes;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Lazy
@Scope("singleton")
public class HardWorkQuotes implements Quotes {

    @PostConstruct
    public void init() {
        System.out.println("HardWorkQuotes Bean Created");
    }

    @Override
    public void getQuotes() {
        System.out.println("Hard Work Quotes:");
        System.out.println("1. Hard work beats talent.");
        System.out.println("2. Success comes through effort.");
        System.out.println("3. Never stop learning.");
        System.out.println("4. Consistency creates results.");
    }

    @PreDestroy
    public void destroy() {
        System.out.println("HardWorkQuotes Bean Destroyed");
    }
}