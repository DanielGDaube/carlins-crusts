package com.pluralsight.ui;

import com.pluralsight.Order;
import com.pluralsight.models.products.GarlicKnots;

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

    public void displayPizzaScreen(){
        boolean condition = true;

        while (condition){
            try {
                System.out.println("Select your crust:");
                System.out.println("Thin|Regular|Thick|Cauliflower");
                String crust = scanner.nextLine();

                System.out.println("Pizza size:");
                System.out.println("8\"|12\"|16\"");
                int size = scanner.nextInt();
                scanner.nextLine();

                System.out.println("Any Toppings?");
                System.out.println("Yes/No");
                if (scanner.nextLine().equalsIgnoreCase("yes")) {
                    int meatPrice;
                    int meatExtra;
                    int cheesePrice;
                    int cheeseExtra;
                    boolean toppingCondition = true;

                    switch (size){
                        case 8 -> {
                            meatPrice = 1
                        }
                        case 12 ->;
                        case 16 ->;
                    }

                    while (toppingCondition) {


                        System.out.println("1) Regular Toppings\n2) Premium Toppings\n0) Go Back");

                        switch (scanner.nextLine()){
                            case "1" -> System.out.println();
                            case "2" ->{
                                System.out.println("----Meats----");
                            }
                            case "0" -> toppingCondition = false;
                        }
                    }
                }
                condition = false;
                }

            catch (Exception e){
                System.err.println("Something Went Wrong!");
            }
        }
    }
    public void displayDrinkScreen(){}
    public void displayCheckoutScreen(){}
}
