package com.pluralsight.models.toppings;

import java.math.BigDecimal;

public abstract class Topping {
    // 1 private field
    private String name;

    // Constructor with 1 parameter
    public Topping(String name) {
        this.name = name;
    }

    // Getter
    public String getName() {return name;}

    // Setter
    public Topping setName(String name) {
        this.name = name;
        return this;
    }

    // Inherited by RegularTopping, Sauce, and PremiumTopping
    // RegularTopping and Sauce return 0
    // PremiumTopping returns price based on size and extra topping amount
    public BigDecimal getTotal(int size){
        return BigDecimal.ZERO;
    }

    @Override
    public String toString() {
        return name + " ";
    }
}
