package com.pluralsight.ui;

import com.pluralsight.Order;
import com.pluralsight.models.products.Drink;
import com.pluralsight.models.products.GarlicKnots;
import com.pluralsight.models.toppings.Cheese;
import com.pluralsight.models.toppings.Meat;
import com.pluralsight.models.toppings.Topping;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class UserInterface {
    private static Scanner scanner = new Scanner(System.in);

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

    // Displays a home screen with the options to start a new order or exit the application
    public void displayHomeScreen(){
        boolean condition = true;

        while (condition){
            try {
                System.out.println("1) New Order\n0) Exit");

                switch (scanner.nextLine()) {
                    case "1" -> displayOrderScreen();
                    case "0" -> condition = false;
                    default -> System.err.println("Invalid input");
                }
            }
            catch (Exception e){
                System.err.println("Something Went Wrong!");
            }
        }
    }

    // Displays current order
    // Displays order screen with options to add menu items, checkout with the order, or cancel the order
    // 1) adds pizza
    // 2) adds a drink
    // 3) adds garlic knots
    // 4) displays the checkout screen
    // 0) cancels the order and returns to the home screen
    public void displayOrderScreen(){
        boolean condition = true;

        while (condition){
            try {
                System.out.println(currentOrder);

                System.out.println("1) Add Pizza\n2) Add Drink");
                System.out.println("3) Add Garlic Knots\n4) Checkout");
                System.out.println("0) Cancel Order");

                switch (scanner.nextLine()) {
                    case "1" -> displayPizzaScreen();
                    case "2" -> displayDrinkScreen();
                    case "3" -> {
                        currentOrder.addProduct(new GarlicKnots("Garlic Knots"));
                        System.out.println("You have added Garlic Knots");
                    }
                    case "4" -> displayCheckoutScreen();
                    case "0" -> {
                        currentOrder = new Order();
                        condition = false;
                    }
                    default -> System.err.println("Invalid input");
                }
            }
            catch (Exception e){
                System.err.println("Something Went Wrong!");
            }
        }
    }
    public void displayPizzaScreen(){}

    // Displays screen to add new drinks to the order
    // User selects size and flavor
    public void displayDrinkScreen(){
        String name = "";

        System.out.println("What size?");
        System.out.println("1) Small|2) Medium|3) Large");
        int size = scanner.nextInt();
        scanner.nextLine();

        System.out.println("What flavor?");
        String flavor = scanner.nextLine();

        switch (size){
            case 1 -> name = name + "Small ";
            case 2 -> name = name + "Medium ";
            case 4 -> name = name + "Large ";
        }
        name = name + flavor;

        currentOrder.addProduct(new Drink(name,size,flavor));
        System.out.println("You have added a drink");
    }
    public void displayCheckoutScreen(){}
}
