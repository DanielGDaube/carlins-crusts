package com.pluralsight.models.toppings;

import java.math.BigDecimal;

public class Cheese extends PremiumTopping {
    // Constructor calling PremiumTopping super constructor
    public Cheese(String name, boolean extra) {
        super(name, extra);
    }

    // Override getTotal() to return cheese price based on size and extra
    // 8" $0.75, $1.05 with extra
    // 12" $1.50, $2.10 with extra
    // 16" $2.25, $3.15 with extra
    @Override
    public BigDecimal getTotal(int size) {
        BigDecimal total = BigDecimal.ZERO;
        BigDecimal extra = BigDecimal.ZERO;

        if (isExtra()){
            switch (size){
                case 8 -> extra = new BigDecimal("0.30");
                case 12 -> extra = new BigDecimal("0.60");
                case 16 -> extra = new BigDecimal("0.90");
            }
        }

        switch (size){
            case 8 -> total = new BigDecimal("0.75").add(extra);
            case 12 -> total = new BigDecimal("1.50").add(extra);
            case 16 -> total = new BigDecimal("2.25").add(extra);
        }

        return total;
    }
}
