package com.pluralsight.models;

import com.pluralsight.models.products.Product;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Order implements Purchasable {
    // 1 private field
    private List<Product> products;

    // Getter
    public List<Product> getProducts() {return products;}

    // Constructor initializes products list
    public Order() {
        this.products = new ArrayList<>();
    }

    // Adds a new product to the order
    public void addProduct(Product product){
        products.add(product);
    }

    // Removes the matching product from the order
    public void removeProduct(Product product){
        products.remove(product);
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

    // Returns a string made of product names
   /* @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();

        for (Product product : products) {
            builder.append(product.getName()).append("\n");
        }
        return builder.toString();
    }*/
}
