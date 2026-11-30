package com.pluralsight;

import com.pluralsight.models.products.Product;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Order implements Purchasable{
    // 1 private field
    private List<Product> products;

    // Constructor initializes products list
    public Order() {
        this.products = new ArrayList<>();
    }

    // Overrides getTotal() to return the total sum of all products in the order
    @Override
    public BigDecimal getTotal() {
        BigDecimal total = BigDecimal.ZERO;

        for (Product product : products) {
            total = total.add(product.getTotal());
        }

        return total;
    }
}
