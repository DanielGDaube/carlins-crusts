package com.pluralsight.models.toppings;

import java.math.BigDecimal;

public class Meat extends PremiumTopping {
    // Constructor calling PremiumTopping super constructor
    public Meat(String name, boolean extra) {
        super(name, extra);
    }

    // Override getTotal() to return meat price based on size and extra
    // 8" $1.00, $1.50 with extra
    // 12" $2.00, $3.00 with extra
    // 16" $3.00, $4.50 with extra
    @Override
    public BigDecimal getTotal(int size) {
        BigDecimal total = BigDecimal.ZERO;
        BigDecimal extra = BigDecimal.ZERO;

        if (isExtra()){
            switch (size){
                case 8 -> extra = new BigDecimal("0.50");
                case 12 -> extra = new BigDecimal("1.00");
                case 16 -> extra = new BigDecimal("1.50");
            }
        }

        switch (size){
            case 8 -> total = new BigDecimal("1.00").add(extra);
            case 12 -> total = new BigDecimal("2.00").add(extra);
            case 16 -> total = new BigDecimal("3.00").add(extra);
        }

        return total;
    }
    }
