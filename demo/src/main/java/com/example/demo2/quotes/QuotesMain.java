package com.example.demo2.quotes;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class QuotesMain implements CommandLineRunner {

    private final PrintQuotesConstructor constructor;
    private final PrintQuotesSetter setter;
    private final PrintQuotesField field;
    private final DisplayQuotes display;

    public QuotesMain(
            PrintQuotesConstructor constructor,
            PrintQuotesSetter setter,
            PrintQuotesField field,
            DisplayQuotes display) {

        this.constructor = constructor;
        this.setter = setter;
        this.field = field;
        this.display = display;
    }

    public static void main(String[] args) {

        ConfigurableApplicationContext context =
                SpringApplication.run(
                        QuotesMain.class, args);

        context.close();
    }

    @Override
    public void run(String... args) {

        System.out.println("\n--- Constructor Injection ---");
        constructor.print();

        System.out.println("\n--- Setter Injection ---");
        setter.print();

        System.out.println("\n--- Field Injection ---");
        field.print();

        System.out.println("\n--- Qualifier Example ---");
        display.display();
    }
}