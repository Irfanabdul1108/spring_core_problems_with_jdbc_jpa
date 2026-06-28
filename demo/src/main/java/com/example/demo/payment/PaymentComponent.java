package com.example.demo.payment;

import org.springframework.stereotype.Component;

@Component
public class PaymentComponent {

    public void payment() {
        System.out.println("Payment Method Called");
    }

    public void validateCC() {
        System.out.println("Credit Card Validated");
    }

    public String process() {
        System.out.println("Payment Processing...");
        return "Payment Successful";
    }
}