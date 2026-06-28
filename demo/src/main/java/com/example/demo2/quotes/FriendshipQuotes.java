package com.example.demo2.quotes;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class FriendshipQuotes implements Quotes {

    @Override
    public void getQuotes() {
        System.out.println("Friendship Quotes:");
        System.out.println("1. A friend in need is a friend indeed.");
        System.out.println("2. True friendship never ends.");
        System.out.println("3. Good friends make life better.");
    }
}