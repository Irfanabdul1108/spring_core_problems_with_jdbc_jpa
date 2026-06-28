package com.example.demo.payment;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PaymentMain implements CommandLineRunner {

    @Autowired
    PaymentComponent paymentComponent;

    public static void main(String[] args) {
        SpringApplication.run(PaymentMain.class, args);
    }

    @Override
    public void run(String... args) {

        paymentComponent.payment();

        paymentComponent.validateCC();

        String result = paymentComponent.process();

        System.out.println(result);
    }
}