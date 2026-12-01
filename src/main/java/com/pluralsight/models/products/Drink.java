package com.pluralsight.models.products;

import java.math.BigDecimal;

public class Drink extends Product {
    // 1 private fields
    private int size;

    // 2 parameter constructor calling Product super constructor
    public Drink(String name, int size) {
        super(name);
        this.size = size;
    }

    // Getter/Setter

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

    @Override
    public String toString() {
        String drinkName = "";

        switch (size){
            case 1 -> drinkName = drinkName + "Small ";
            case 2 -> drinkName = drinkName + "Medium ";
            case 3 -> drinkName = drinkName + "Large ";
        }
        drinkName = drinkName + getName() + " $" +getTotal() +"\n";
        return drinkName;
    }
}
