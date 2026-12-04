package com.pluralsight.models.toppings;

import java.math.BigDecimal;

public abstract class PremiumTopping extends Topping {
    // 1 unique private field
    private boolean extra;

    // Constructor with 2 parameters calling Topping super constructor
    public PremiumTopping(String name, boolean extra) {
        super(name);
        this.extra = extra;
    }

    // Getter
    public boolean isExtra() {return extra;}

    // Setter
    public PremiumTopping setExtra(boolean extra) {
        this.extra = extra;
        return this;
    }

    // Override getTotal to return a price based on size and extra amount
    // Overridden in Meat and Cheese classes to replace placeholder values with unique costs
    @Override
    public BigDecimal getTotal(int size) {
        BigDecimal total = BigDecimal.ZERO;
        BigDecimal extra = BigDecimal.ZERO;

        if (isExtra()){
            switch (size){
                case 8 -> extra = new BigDecimal("1");
                case 12 -> extra = new BigDecimal("2");
                case 16 -> extra = new BigDecimal("3");
            }
        }

        switch (size){
            case 8 -> total = new BigDecimal("1").add(extra);
            case 12 -> total = new BigDecimal("2").add(extra);
            case 16 -> total = new BigDecimal("3").add(extra);
        }

        return total;
    }

    @Override
    public String toString() {
        StringBuilder toppingName = new StringBuilder();

        if (isExtra()){
            toppingName.append("Extra ");
        }
        super.setName(toppingName.append(getName()).toString());
        return getName();
    }
}
