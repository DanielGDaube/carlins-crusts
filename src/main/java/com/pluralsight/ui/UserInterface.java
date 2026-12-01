package com.pluralsight.ui;

import com.pluralsight.MenuLoader;
import com.pluralsight.Order;
import com.pluralsight.ReceiptWriter;
import com.pluralsight.models.products.Drink;
import com.pluralsight.models.products.Pizza;
import com.pluralsight.models.products.Product;
import com.pluralsight.models.toppings.PremiumTopping;
import com.pluralsight.models.toppings.Topping;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class UserInterface {
    private static Scanner scanner = new Scanner(System.in);

    private static final String DATETIME_PATTERN = "yyyyMMdd-HHmmss";

    private static final DateTimeFormatter DATETIME_FMT = DateTimeFormatter.ofPattern(DATETIME_PATTERN);

    // 2 private fields
    private Order currentOrder;
    private MenuLoader menuLoader;

    // Constructor
    // Initializes menu
    public UserInterface(Order currentOrder) {
        this.currentOrder = currentOrder;
        menuLoader = new MenuLoader();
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
                System.out.println("3) Add Garlic Knots $1.50\n4) Checkout");
                System.out.println("0) Cancel Order");

                switch (scanner.nextLine()) {
                    case "1" -> displayPizzaScreen();
                    case "2" -> displayDrinkScreen();
                    case "3" -> {
                        currentOrder.addProduct(menuLoader.getGarlicKnots());
                        System.out.println("You have added Garlic Knots");
                    }
                    case "4" -> {
                        displayCheckoutScreen();
                        condition = false;
                    }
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

    // Displays a screen that lets the customer customize a pizza and add it to the order
    // Customer chooses crust, size, toppings, and stuffed crust
    // Choosing to add toppings calls displayToppingScreen()
    public void displayPizzaScreen(){
        List<Topping> toppings = new ArrayList<>();

            try {
                System.out.println("Select your crust:");
                System.out.println("Thin|Regular|Thick|Cauliflower");
                String crust = scanner.nextLine();

                System.out.println("Pizza size:");
                System.out.println("8\" $8.50|12\" $12.00|16\" $16.50");
                int size = scanner.nextInt();
                scanner.nextLine();

                System.out.println("Any Toppings?");
                System.out.println("Yes/No");
                if (scanner.nextLine().equalsIgnoreCase("yes")) {
                    displayToppingScreen(size, toppings);
                }

                System.out.println("Would you like stuffed crust?");
                System.out.println("Yes/No");
                boolean stuffedCrust = scanner.nextLine().equalsIgnoreCase("yes");

                String name = size + "\" " + crust + " Crust";

                Pizza pizza = new Pizza(name, size, crust, stuffedCrust);
                if (!toppings.isEmpty()){
                    for (Topping topping : toppings) {
                        pizza.addTopping(topping);
                    }
                }

                currentOrder.addProduct(pizza);
            }
            catch (Exception e){
                System.err.println("Something Went Wrong!");
            }
    }

    // Displays screen to add new drinks to the order
    // User selects size and flavor
    public void displayDrinkScreen(){
        String name = "";

        System.out.println("What size?");
        System.out.println("1) Small $2.00|2) Medium $2.50|3) Large $3.00");
        int size = scanner.nextInt();
        scanner.nextLine();

        System.out.println("What flavor?");
        String flavor = scanner.nextLine();

        switch (size){
            case 1 -> name = name + "Small ";
            case 2 -> name = name + "Medium ";
            case 3 -> name = name + "Large ";
        }
        name = name + flavor;

        currentOrder.addProduct(new Drink(name,size,flavor));
        System.out.println("You have added a drink");
    }
    public void displayCheckoutScreen(){
        try {
            if (!currentOrder.getProducts().isEmpty()) {
                System.out.println("----Current Order----");
                for (Product product : currentOrder.getProducts()) {
                    System.out.print(product);
                }
                System.out.println("Your total is $" + currentOrder.getTotal());

                System.out.println("Would you like to proceed with checkout?");
                System.out.println("Yes) checkout  No) return to menu");

                if (scanner.nextLine().equalsIgnoreCase("yes")) {
                    ReceiptWriter receiptWriter = new ReceiptWriter(currentOrder);

                    String fileName = LocalDateTime.now().format(DATETIME_FMT);
                    fileName = fileName + ".txt";

                    receiptWriter.writeReceipt(fileName);
                }
            } else {
                System.out.println("There are no items in the order");
            }
        }
        catch (Exception e){
            System.err.println("Something Went Wrong!");
        }
    }

    // Displays menus for customers to select different toppings for their pizza and displays current selected toppings
    // Users can choose to view Regular Toppings, Premium Toppings, and Sauces. Selecting 0 returns to the main pizza screen
    // Users can add any amount of toppings to their pizza
    // Premium toppings display a price based on pizza size.
    // After selecting a premium topping the customer will be asked if they want extra for an added cost
    public void displayToppingScreen(int size, List<Topping> toppings){
        boolean condition = true;

        while (condition){
            try {
                if (!toppings.isEmpty()){
                    System.out.println("Current Toppings");
                    for (Topping topping : toppings) {
                        System.out.print(topping + " ");
                    }
                }

                System.out.println();
                System.out.println("1) Regular Toppings\n2) Premium Toppings\n3) Sauces\n0) Go Back");

                switch (scanner.nextLine()){
                    case "1" -> {
                        // Displays the regular topping options, 0 returns to the topping screen options
                        while (true) {
                            menuLoader.loadRegularToppings();

                            System.out.println("----Regular Toppings----");
                            for (int i = 0; i < menuLoader.getRegularToppings().size(); i++) {
                                System.out.print(i + 1 + ") " + menuLoader.getRegularToppings().get(i) + " ");
                            }
                            System.out.print("0) Go Back");
                            System.out.println();

                            int input = scanner.nextInt();
                            scanner.nextLine();

                            if (input == 0) {
                                break;
                            }

                            Topping topping = menuLoader.getRegularToppings().get(input - 1);

                            toppings.add(topping);
                            System.out.println(topping + " has been added");
                        }
                    }
                    case "2" -> {
                        // Displays the premium topping options and related cost, 0 returns to the topping screen options
                        while (true) {
                            menuLoader.loadPremiumToppings();

                            System.out.println("----Premium Toppings----");
                            System.out.println("$" + menuLoader.getMeat().getTotal(size) + " each for meats and $"
                                    + menuLoader.getCheese().getTotal(size) + " each for cheese");
                            for (int i = 0; i < menuLoader.getPremiumToppings().size(); i++) {
                                System.out.print(i + 1 + ") " + menuLoader.getPremiumToppings().get(i) + " ");
                            }
                            System.out.print("0) Go Back");
                            System.out.println();

                            int input = scanner.nextInt();
                            scanner.nextLine();

                            if (input == 0) {
                                break;
                            }

                            Topping topping = menuLoader.getPremiumToppings().get(input - 1);

                            // Sets extra to true to calculate the extra cost so it can be displayed, then sets extra back to false
                            ((PremiumTopping) topping).setExtra(true);
                            BigDecimal extraCost = topping.getTotal(size);
                            ((PremiumTopping) topping).setExtra(false);
                            extraCost = extraCost.subtract(topping.getTotal(size));

                            System.out.println("Extra? +$" + extraCost);
                            System.out.println("Yes/No");

                            if (scanner.nextLine().equalsIgnoreCase("yes")) {
                                ((PremiumTopping) topping).setExtra(true);
                            }

                            toppings.add(topping);
                            System.out.println(topping + " has been added");
                        }
                    }
                    case "3" -> {
                        // Displays the sauce options, 0 returns to the topping screen options
                        while (true) {
                            menuLoader.loadSauces();

                            System.out.println("----Sauces----");
                            for (int i = 0; i < menuLoader.getSauces().size(); i++) {
                                System.out.print(i + 1 + ") " + menuLoader.getSauces().get(i) + " ");
                            }
                            System.out.print("0) Go Back");
                            System.out.println();

                            int input = scanner.nextInt();
                            scanner.nextLine();

                            if (input == 0) {
                                break;
                            }

                            Topping topping = menuLoader.getSauces().get(input - 1);

                            toppings.add(topping);
                            System.out.println(topping + " has been added");
                        }
                    }
                    case "0" -> condition = false;
                    default -> System.out.println("Invalid Input");
                }

            }
            catch (Exception e){
                System.err.println("Something Went Wrong!");
            }
        }
    }
}
