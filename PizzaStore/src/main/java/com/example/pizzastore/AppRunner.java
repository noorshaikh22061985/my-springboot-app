package com.example.pizzastore;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class AppRunner implements CommandLineRunner {

    @Autowired
    private PizzaStore pizzaStore;

    @Override
    public void run(String... args) throws Exception {
        System.out.println(pizzaStore.orderPizza());
    }
}
