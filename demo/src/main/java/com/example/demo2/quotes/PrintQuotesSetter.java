package com.example.demo2.quotes;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PrintQuotesSetter {

    private Quotes quotes;

    @Autowired
    public void setQuotes(Quotes quotes) {
        this.quotes = quotes;
    }

    public void print() {
        quotes.getQuotes();
    }
}