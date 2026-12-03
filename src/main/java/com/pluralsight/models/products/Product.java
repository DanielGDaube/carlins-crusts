package com.pluralsight.models.products;

import com.pluralsight.models.Purchasable;

import java.math.BigDecimal;

public abstract class Product implements Purchasable {
    // 1 private field
    private String name;

    // Getter/Setter
    public String getName() {
        return name;
    }

    public Product setName(String name) {
        this.name = name;
        return this;
    }

    // 1 parameter constructor
    public Product(String name) {
        this.name = name;
    }

    // Implements override from Purchasable to be used in child classes
    @Override
    public BigDecimal getTotal() {
        return null;
    }

    /*@Override
    public String toString() {
        return name + " $" + getTotal() + "\n";
    }*/
}
