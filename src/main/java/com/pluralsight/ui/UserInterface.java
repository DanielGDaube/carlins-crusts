package com.pluralsight.ui;

import com.pluralsight.Order;

public class UserInterface {
    // 1 private field
    private Order currentOrder;

    // Constructor
    public UserInterface(Order currentOrder) {
        this.currentOrder = currentOrder;
    }

    // Getter/Setter
    public Order getCurrentOrder() {return currentOrder;}

    public UserInterface setCurrentOrder(Order currentOrder) {
        this.currentOrder = currentOrder;
        return this;
    }
}
