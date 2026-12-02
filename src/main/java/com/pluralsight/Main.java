package com.pluralsight;

import com.pluralsight.models.Order;
import com.pluralsight.ui.UserInterface;

public class Main {
    public static void main(String[] args) {
        UserInterface orderInterface = startOrder();

        orderInterface.displayHomeScreen();
    }

    public static UserInterface startOrder(){
        Order currentOrder = new Order();

        return new UserInterface(currentOrder);
    }
}
