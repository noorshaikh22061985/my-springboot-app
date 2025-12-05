package com.example.pizzastore;

import org.springframework.stereotype.Component;

@Component
public class Pizza {

    public String preparePizza() {
        return "🍕 Pizza is being prepared with cheese and toppings!";
    }
}
