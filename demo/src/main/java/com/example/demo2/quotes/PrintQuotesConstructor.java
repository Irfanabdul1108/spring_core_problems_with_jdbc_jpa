package com.example.demo2.quotes;

import org.springframework.stereotype.Component;

@Component
public class PrintQuotesConstructor {

    private final Quotes quotes;

    public PrintQuotesConstructor(Quotes quotes) {
        this.quotes = quotes;
    }

    public void print() {
        quotes.getQuotes();
    }
}