package com.pluralsight.models.products;

import java.math.BigDecimal;

public class Drink extends Product {
    // 2 private fields
    private int size;
    private String flavor;

    // 3 parameter constructor callin Product super constructor
    public Drink(String name, int size, String flavor) {
        super(name);
        this.size = size;
        this.flavor = flavor;
    }

    // Getters/Setters
    public String getFlavor() {return flavor;}

    public Drink setFlavor(String flavor) {
        this.flavor = flavor;
        return this;
    }

    public int getSize() {return size;}

    public Drink setSize(int size) {
        this.size = size;
        return this;
    }

    // Overrides getTotal() to return price base on drink size
    // 1 (small) $2.00
    // 2 (medium) $2.50
    // 3 (large) $3.00
    @Override
    public BigDecimal getTotal() {
        BigDecimal total = BigDecimal.ZERO;

        switch (size){
            case 1 -> total = new BigDecimal("2.00");
            case 2 -> total = new BigDecimal("2.50");
            case 3 -> total = new BigDecimal("3.00");
        }
        return total;
    }
}
