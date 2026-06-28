package com.example.demo2.quotes;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class DisplayQuotes {

    private final Quotes quotes;

    public DisplayQuotes(
            @Qualifier("hardWorkQuotes") Quotes quotes) {

        this.quotes = quotes;
    }

    public void display() {
        quotes.getQuotes();
    }
}