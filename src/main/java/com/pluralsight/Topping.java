package com.pluralsight;

import java.math.BigDecimal;

public abstract class Topping {
    private String name;

    public Topping(String name) {
        this.name = name;
    }

    public String getName() {return name;}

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
}
