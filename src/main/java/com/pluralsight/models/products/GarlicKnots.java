package com.pluralsight.models.products;

import java.math.BigDecimal;

public class GarlicKnots extends Product{
    // Constructor calls Product super constructor
    public GarlicKnots(String name) {
        super(name);
    }

    // Overrides getTotal() to return flat rate of $1.50
    @Override
    public BigDecimal getTotal() {
        return new BigDecimal("1.50");
    }

    @Override
    public String toString() {
        return getName();
    }
}
