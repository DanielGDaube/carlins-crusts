package com.pluralsight.models.products;

import com.pluralsight.models.toppings.Sauce;
import com.pluralsight.models.toppings.Topping;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Pizza extends Product {
    // 5 private fields
    private int size;
    private String crust;
    private boolean stuffedCrust;
    private boolean signature;
    private List<Topping> toppings;

    // 5 parameter constructor calling Product super constructor
    // Initializes the toppings list
    public Pizza(String name, int size, String crust, boolean stuffedCrust, boolean signature) {
        super(name);
        this.size = size;
        this.crust = crust;
        this.stuffedCrust = stuffedCrust;
        this.signature = signature;
        this.toppings = new ArrayList<>();
    }

    // Getters/Setters
    public int getSize() {return size;}

    public Pizza setSize(int size) {
        this.size = size;
        return this;
    }

    public String getCrust() {return crust;}

    public Pizza setCrust(String crust) {
        this.crust = crust;
        return this;
    }

    public boolean isStuffedCrust() {return stuffedCrust;}

    public Pizza setStuffedCrust(boolean stuffedCrust) {
        this.stuffedCrust = stuffedCrust;
        return this;
    }

    public List<Topping> getToppings() {return toppings;}

    public Pizza setToppings(List<Topping> toppings) {
        this.toppings = toppings;
        return this;
    }

    public boolean isSignature() {return signature;}

    public Pizza setSignature(boolean signature) {
        this.signature = signature;
        return this;
    }

    // Adds a new topping to the pizza
    public void addTopping(Topping topping){
        toppings.add(topping);
    }

    // Returns the price of a pizza based on size plus the total cost of toppings
    @Override
    public BigDecimal getTotal() {
        BigDecimal total = BigDecimal.ZERO;

        switch (size){
            case 8 -> total = new BigDecimal("8.50");
            case 12 -> total = new BigDecimal("12.00");
            case 16 -> total = new BigDecimal("16.50");
        }

        for (Topping topping : toppings) {
            total = total.add(topping.getTotal(size));
        }

        return total;
    }

    @Override
    public String toString() {
        StringBuilder pizzaString = new StringBuilder();

        if (signature){
            pizzaString.append(getName().toUpperCase()).append(": ");
        }
        pizzaString.append(size).append("\" ");
        if (stuffedCrust){
            pizzaString.append("Stuffed ");
        }
        pizzaString.append(crust).append(" crust");
        if (!toppings.isEmpty()){
            pizzaString.append("\n  Toppings: ");

            toppings.stream() // Finds duplicate toppings and adds them as one line
                    .map(Topping::getName).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                    .forEach((toppingName, frequency) -> {
                        if (frequency > 1){
                            pizzaString.append(toppingName).append(" X").append(frequency).append(" ");
                        }
                        else {
                            pizzaString.append(toppingName).append(" ");
                        }
                    });
            }
        pizzaString.append("\n");

        return pizzaString.toString();
    }
}
