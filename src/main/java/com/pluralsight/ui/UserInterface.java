package com.pluralsight.ui;

import com.pluralsight.Order;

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

    public void displayOrderScreen(){}
}
