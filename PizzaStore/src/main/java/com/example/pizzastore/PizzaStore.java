package com.example.pizzastore;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PizzaStore {

    @Autowired
    private Pizza pizza;

    public String orderPizza() {
        return "Order received → " + pizza.preparePizza();
    }
}
