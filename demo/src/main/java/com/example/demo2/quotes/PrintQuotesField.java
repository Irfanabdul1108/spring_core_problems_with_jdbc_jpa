package com.example.demo2.quotes;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PrintQuotesField {

    @Autowired
    private Quotes quotes;

    public void print() {
        quotes.getQuotes();
    }
}