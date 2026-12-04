package com.pluralsight.ui;

import com.pluralsight.services.MenuLoader;
import com.pluralsight.models.Order;
import com.pluralsight.services.ReceiptWriter;
import com.pluralsight.models.products.Drink;
import com.pluralsight.models.products.GarlicKnots;
import com.pluralsight.models.products.Pizza;
import com.pluralsight.models.products.Product;
import com.pluralsight.models.toppings.PremiumTopping;
import com.pluralsight.models.toppings.Topping;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class UserInterface {
    private static final Scanner scanner = new Scanner(System.in);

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
                System.out.println("\n---Welcome To Carlin's Crusts---\n");
                System.out.println("1) New Order\n0) Exit");

                switch (scanner.nextLine().trim()) {
                    case "1" -> displayOrderScreen();
                    case "0" -> condition = false;
                    default -> displayError();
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
                displayCurrentOrder();

                System.out.println("\n----What Would You Like----");
                System.out.println("1) Add Pizza\n2) Add Drink");
                System.out.println("3) Add Garlic Knots $1.50\n4) Checkout");
                System.out.println("5) Edit Item\n0) Cancel Order");

                switch (scanner.nextLine().trim()) {
                    case "1" -> displayPizzaScreen();
                    case "2" -> displayDrinkScreen();
                    case "3" -> {
                        currentOrder.addProduct(menuLoader.getGarlicKnots());
                        System.out.println("You have added Garlic Knots");
                    }
                    case "4" -> {
                        displayCheckoutScreen();
                        if (currentOrder.getProducts().isEmpty()){
                            condition = false;
                        }
                    }
                    case "5" -> displayEditScreen();
                    case "0" -> {
                        currentOrder = new Order();
                        condition = false;
                    }
                    default -> displayError();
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
        boolean condition = true;
        String crust;
        int size;

        while (condition) {
            System.out.println("\n---Pizzas---");

            List<Topping> toppings = new ArrayList<>();
            try {
                System.out.println("1) Build Your Own 2) Signature Pizzas");
                System.out.println("0) Cancel");

                switch (scanner.nextLine().trim()){
                    case "1" ->{}
                    case "2" -> {
                        displaySignaturePizzaScreen();
                        return;
                    }
                    case "0" -> {
                        return;
                    }
                    default -> {
                        displayError();
                        continue;
                    }
                }

                System.out.println("\nSelect your crust:");
                System.out.println("1) Thin 2) Regular 3) Thick 4) Cauliflower");
                System.out.println("0) Cancel");

                switch (scanner.nextLine().trim()){
                    case "1" -> crust = "Thin";
                    case "2" -> crust = "Regular";
                    case "3" -> crust = "Thick";
                    case "4" -> crust = "Cauliflower";
                    case "0" -> {
                        return;
                    }
                    default -> {
                        displayError();
                        continue;
                    }
                }

                System.out.println("\nPizza size:");
                System.out.println("1) 8\" $8.50 2) 12\" $12.00 3) 16\" $16.50");
                System.out.println("0) Cancel");

                switch (scanner.nextLine().trim()){
                    case "1" -> size = 8;
                    case "2" -> size = 12;
                    case "3" -> size = 16;
                    case "0" -> {
                        return;
                    }
                    default -> {
                        displayError();
                        continue;
                    }
                }

                System.out.println("\nAny Toppings?");
                System.out.println("1) Yes 2) No");
                System.out.println("0) Cancel");

                switch (scanner.nextLine().trim()){
                    case "1" -> displayToppingScreen(size, toppings);
                    case "2" ->{}
                    case "0" -> {
                        return;
                    }
                    default -> {
                        displayError();
                        continue;
                    }
                }

                System.out.println("\nWould you like stuffed crust?");
                System.out.println("1) Yes 2) No");
                System.out.println("0) Cancel");
                boolean stuffedCrust = false;

                switch (scanner.nextLine().trim()){
                    case "1" -> {
                        stuffedCrust = true;
                        System.out.println("\nCrust is stuffed");
                    }
                    case "2" -> System.out.println("\nCrust is not stuffed");
                    case "0" -> {
                        return;
                    }
                    default -> {
                        displayError();
                        continue;
                    }
                }

                StringBuilder name = new StringBuilder(size + "\" ");
                if (stuffedCrust){
                    name.append("Stuffed ");
                }
                name.append(crust).append(" Crust\n");

                Pizza pizza = new Pizza(name.toString(), size, crust, stuffedCrust,false);

                if (!toppings.isEmpty()) {
                    toppings.sort(Comparator.comparing(Topping::getName));
                    for (Topping topping : toppings) {
                        pizza.addTopping(topping);
                    }
                }

                currentOrder.addProduct(pizza);
                System.out.println("\n" + pizza + " has been added");
                condition = false;
            } catch (Exception e) {
                System.err.println("Something Went Wrong!");
            }
        }
    }

    public void displaySignaturePizzaScreen(){
        while (true) {
            try {
                menuLoader.loadPizzas();

                Pizza pizza = displayMenuList(menuLoader.getSignaturePizzas(),"signaturePizzas",0);

                if (pizza == null){
                    break;
                }

                System.out.println("\nWould you like to edit?");
                System.out.println("1) Edit 2) Continue");

                switch (scanner.nextLine().trim()) {
                    case "1" -> displayPizzaEditScreen(pizza);
                    case "2" -> {}
                    default -> {
                        displayError();
                        continue;
                    }
                }

                currentOrder.getProducts().add(pizza);
                System.out.println("\n" + pizza + " has been added");
                break;
            } catch (Exception e) {
                System.err.println("Something Went Wrong!");
            }
        }
    }

    // Displays screen to add new drinks to the order
    // User selects size and drink
    public void displayDrinkScreen(){
        int size;
        String name;

        while (true) {
            try {
                System.out.println("\n----Drinks----");
                System.out.println("What size?");
                System.out.println("1) Small $2.00 2) Medium $2.50 3) Large $3.00");
                System.out.println("0) Cancel");

                switch (scanner.nextLine().trim()) {
                    case "1" -> {
                        size = 1;
                        name = "Small ";
                    }
                    case "2" -> {
                        size = 2;
                        name = "Medium ";
                    }
                    case "3" -> {
                        size = 3;
                        name = "Large ";
                    }
                    case "0" -> {
                        return;
                    }
                    default -> {
                        displayError();
                        continue;
                    }
                }

                System.out.println("\nWhat drink?");
                System.out.println("1) Cola 2) Lemonade 3) Iced Tea");
                System.out.println("0) Cancel");

                switch (scanner.nextLine().trim()) {
                    case "1" -> name = name + "Cola";
                    case "2" -> name = name + "Lemonade";
                    case "3" -> name = name + "Iced Tea";
                    case "0" -> {
                        return;
                    }
                    default -> {
                        displayError();
                        continue;
                    }
                }

                currentOrder.addProduct(new Drink(name, size));
                System.out.println("\nYou have added a drink");
                break;
            }
            catch (Exception e){
                System.err.println("Something Went Wrong!");
            }
        }
    }

    // Displays current items in the order and total cost
    // User can choose to check out or return to the menu
    // Selecting yes returns to the main menu and writes a receipt
    public void displayCheckoutScreen(){
        if (!currentOrder.getProducts().isEmpty()) {
            boolean condition = true;

            while (condition) {
                try {
                    displayCurrentOrder();

                    System.out.println("Your total is: $" + currentOrder.getTotal());
                    System.out.println("---------------------");

                    System.out.println("\nWould you like to proceed with checkout?");
                    System.out.println("Yes) checkout  No) return to menu");

                    switch (scanner.nextLine().toLowerCase().trim()){
                        case "yes" ->{
                            ReceiptWriter receiptWriter = new ReceiptWriter(currentOrder);

                            // Uses the current date and time to create the receipt file name
                            String fileName = LocalDateTime.now().format(DATETIME_FMT);
                            fileName = fileName + ".txt";

                            receiptWriter.writeReceipt(fileName);

                            currentOrder = new Order();
                            condition = false;
                        }
                        case "no" -> condition = false;
                        default -> displayError();
                    }
                } catch (Exception e) {
                    System.err.println("Something Went Wrong!");
                }
            }
        }
        else {
            System.out.println("There are no items in the order");
        }
    }

    // Allows a user to edit and remove items from the order
    // Displays all items and lets the user select one
    // Asks the user if they would like to remove or edit the item
    // Garlic Knots cannot be edited
    // Asks the user what they would like to edit about the item
    public void displayEditScreen(){
        if (!currentOrder.getProducts().isEmpty()) {
            while (true) {
                try {

                    Product editProduct = displayMenuList(currentOrder.getProducts(), "itemEdit", 0);

                    if (editProduct == null) {
                        break;
                    }

                    boolean condition = true;

                    while (condition) {
                        displayEditHeader();
                        System.out.println("What would you like to do?");
                        System.out.println("1) Remove Item");
                        if (!(editProduct instanceof GarlicKnots)) { // Does not display edit option for garlic knots as they cannot be edited
                            System.out.println("2) Edit Item");
                        }
                        System.out.println("0) Go Back");

                        switch (scanner.nextLine().trim()) {
                            case "1" -> { // Removes the product
                                currentOrder.removeProduct(editProduct);
                                System.out.println(editProduct + " has been removed");
                                condition = false;
                            }
                            case "2" -> { // Displays related edit screen for the selected product, reads as invalid input for garlic knots
                                if (editProduct instanceof Drink) {
                                    displayDrinkEditScreen(editProduct);
                                    condition = false;
                                } else if (editProduct instanceof Pizza) {
                                    displayPizzaEditScreen(editProduct);
                                    condition = false;
                                } else {
                                    displayError();
                                }
                            }
                            case "0" -> condition = false;
                            default -> displayError();
                        }
                    }
                    break;
                } catch (Exception e) {
                    System.err.println("Something Went Wrong!");
                }
            }
        }
        else {
            System.out.println("There are no items in the order");
        }
    }

    // Gives the user the option to change the size or type of their drink
    public void displayDrinkEditScreen(Product editProduct){
        boolean condition = true;

        while (condition) {
            try {
                displayEditHeader();
                System.out.println("1) Change Size\n2) Change Drink\n0) Go Back");

                switch (scanner.nextLine().trim()) {
                    case "1" -> {
                        int size = 0;
                        String sizeName = "";

                        displayEditHeader();
                        System.out.println("What size would you like?");
                        System.out.println("1) Small\n2) Medium\n3) Large");
                        System.out.println("0) Cancel");


                        switch (scanner.nextLine().trim()) {
                            case "1" -> {
                                size = 1;
                                sizeName = "Small";
                            }
                            case "2" -> {
                                size = 2;
                                sizeName = "Medium";
                            }
                            case "3" -> {
                                size = 3;
                                sizeName = "Large";
                            }
                            case "0" -> {
                            }
                            default -> displayError();
                        }
                        ((Drink) editProduct).setSize(size);
                        System.out.println("Size has been changed to " + sizeName);
                    }
                    case "2" -> {
                        String name = "";

                        displayEditHeader();
                        System.out.println("What drink do you want?");
                        System.out.println("1) Cola 2) Lemonade 3) Iced Tea");
                        System.out.println("0) Cancel");

                        switch (scanner.nextLine().trim()) {
                            case "1" -> name = "Cola";
                            case "2" -> name = "Lemonade";
                            case "3" -> name = "Iced Tea";
                            case "0" -> {
                            }
                            default -> displayError();
                        }
                        System.out.println("Drink has been changed to " + name);

                        // Ensures the size is displayed when display the order
                        switch (((Drink) editProduct).getSize()) {
                            case 1 -> name = "Small " + name;
                            case 2 -> name = "Medium " + name;
                            case 3 -> name = "Large " + name;
                        }

                        editProduct.setName(name);

                    }
                    case "0" -> condition = false;
                    default -> displayError();
                }
            }
            catch (Exception e){
                System.err.println("Something Went Wrong!");
            }
        }
    }

    // Gives the user the options to change crust, size, stuffed crust choice, and toppings on their pizza
    public void displayPizzaEditScreen(Product editProduct){
        boolean condition = true;
        String crust = "";
        int size = 0;

        while (condition) {
            try {
                displayEditHeader();
                System.out.println("1) Change Crust\n2) Change Size\n3) Change Stuffed Crust\n4) Edit Toppings\n0) Go Back");

                switch (scanner.nextLine().trim()) {
                    case "1" -> {
                        displayEditHeader();
                        System.out.println("What Crust?");
                        System.out.println("1) Thin 2) Regular 3) Thick 4) Cauliflower");

                        switch (scanner.nextLine().trim()) {
                            case "1" -> crust = "Thin";
                            case "2" -> crust = "Regular";
                            case "3" -> crust = "Thick";
                            case "4" -> crust = "Cauliflower";
                        }

                        ((Pizza) editProduct).setCrust(crust);

                        System.out.println("Crust changed to " + crust);
                    }
                    case "2" -> {
                        displayEditHeader();
                        System.out.println("What Size?");
                        System.out.println("1) 8\" $8.50 2) 12\" $12.00 3) 16\" $16.50");

                        switch (scanner.nextLine().trim()) {
                            case "1" -> size = 8;
                            case "2" -> size = 12;
                            case "3" -> size = 16;
                        }

                        ((Pizza) editProduct).setSize(size);

                        System.out.println("Size changed to " + size + "\"");
                    }
                    case "3" -> {
                        ((Pizza) editProduct).setStuffedCrust(!((Pizza) editProduct).isStuffedCrust());

                        System.out.println("Stuffed crust selection has been changed");
                    }
                    case "4" ->
                            displayToppingScreen(((Pizza) editProduct).getSize(), ((Pizza) editProduct).getToppings());
                    case "0" -> condition = false;
                    default -> displayError();
                }
            }
            catch (Exception e){
                System.err.println("Something Went Wrong!");
            }
        }
    }

    // Displays menus for customers to select different toppings for their pizza and displays current selected toppings
    // Users can choose to view Regular Toppings, Premium Toppings, and Sauces. Selecting 0 returns to the main pizza screen
    // Users can add any amount of toppings to their pizza
    // Premium toppings display a price based on pizza size.
    // After selecting a premium topping the customer will be asked if they want extra for an added cost
    public void displayToppingScreen(int size, List<Topping> toppings){
        while (true){
            try {
                if (!toppings.isEmpty()){
                    System.out.println("Current Toppings");
                    displayCurrentToppings(toppings);
                }

                System.out.println("\n----Toppings----");
                System.out.println("1) Regular Toppings\n2) Premium Toppings\n3) Sauces\n4) Edit Toppings\n0) Go Back");

                switch (scanner.nextLine().trim()){
                    case "1" -> {
                        // Displays the regular topping options, 0 returns to the topping screen options
                            menuLoader.loadRegularToppings();

                            Topping topping = displayMenuList(menuLoader.getRegularToppings(),"regularToppings",size);

                            if (topping == null){
                                break;
                            }

                            toppings.add(topping);
                            System.out.println(topping + " has been added");
                    }
                    case "2" -> {
                        // Displays the premium topping options and related cost, 0 returns to the topping screen options
                        boolean condition = true;

                        while (condition){
                            menuLoader.loadPremiumToppings();

                            Topping topping = displayMenuList(menuLoader.getPremiumToppings(),"premiumToppings",size);

                            if (topping == null){
                                break;
                            }

                            // Sets extra to true to calculate the extra cost so it can be displayed, then sets extra back to false
                            ((PremiumTopping) topping).setExtra(true);
                            BigDecimal extraCost = topping.getTotal(size);
                            ((PremiumTopping) topping).setExtra(false);
                            extraCost = extraCost.subtract(topping.getTotal(size));

                            System.out.println("Extra? +$" + extraCost);
                            System.out.println("1) Yes 2) No");
                            System.out.println("0) Cancel");

                            switch (scanner.nextLine().trim()){
                                case "1" -> ((PremiumTopping) topping).setExtra(true);
                                case "2" ->{}
                                case "0" -> {
                                    continue;
                                }
                                default -> {
                                    displayError();
                                    continue;
                                }
                            }

                            toppings.add(topping);
                            System.out.println(topping + " has been added");
                            condition = false;
                            }
                    }
                    case "3" -> {
                        // Displays the sauce options, 0 returns to the topping screen options
                            menuLoader.loadSauces();

                            Topping topping = displayMenuList(menuLoader.getSauces(),"sauces",size);

                            if (topping == null){
                                break;
                            }

                            toppings.add(topping);
                            System.out.println(topping + " has been added");
                    }
                    case "4" -> displayToppingEditScreen(toppings); // Displays the topping edit options
                    case "0" -> {
                        return;
                    }
                    default -> displayError();
                }

            }
            catch (Exception e){
                System.err.println("Something Went Wrong!");
            }
        }
    }

    // Lets the user remove toppings and change the extra choice for premium toppings
    public void displayToppingEditScreen(List<Topping> toppings){
        if (!toppings.isEmpty()) {
            boolean condition = true;

            while (condition) {
                Topping editTopping = displayMenuList(toppings,"toppingEdit",0);

                if (editTopping == null){
                    break;
                }

                displayEditHeader();
                    System.out.println("What would you like to do?");
                    System.out.println("1) Remove Topping");
                    if (editTopping instanceof PremiumTopping) { // Only premium toppings can be edited
                        System.out.println("2) Edit Topping");
                    }
                    System.out.println("0) Go Back");

                    switch (scanner.nextLine().trim()) {
                        case "1" -> { // Removes the topping
                            toppings.remove(editTopping);
                            System.out.println(editTopping.getName() + " removed");
                            condition = false;
                        }
                        case "2" -> { // Changes the extra boolean on premium topping
                            if (editTopping instanceof PremiumTopping) {
                                ((PremiumTopping) editTopping).setExtra((!((PremiumTopping) editTopping).isExtra()));

                                if (((PremiumTopping) editTopping).isExtra()){
                                    System.out.println(editTopping.getName() + " changed to Extra " + editTopping.getName());
                                }
                                else {
                                    System.out.println("Extra " + editTopping.getName() + " changed to " + editTopping.getName());
                                }
                            }
                        }
                        case "0" -> condition = false;
                    }
                }
        }
        else {
            System.out.println("No toppings available to edit");
        }
    }

    // Takes in a list and displays the items within it with numbers
    // User can select an item by entering the matching number
    public <T> T displayMenuList(List<T> list, String menuType, int pizzaSize){
        T item = null;

        if (!list.isEmpty()) {
            while (true) {
                try {
                    switch (menuType) { // Prints the matching header for the list being displayed
                        case "itemEdit" -> System.out.println("\nSelect an item to edit");
                        case "toppingEdit" -> System.out.println("\nSelect a topping to edit");
                        case "regularToppings" -> System.out.println("\n----Regular Toppings----");
                        case "premiumToppings" -> {
                            System.out.println("\n----Premium Toppings----");
                            System.out.println("$" + menuLoader.getMeat().getTotal(pizzaSize) + " each for meats and $"
                                    + menuLoader.getCheese().getTotal(pizzaSize) + " each for cheese");
                        }
                        case "sauces" -> System.out.println("\n----Sauces----");
                        case "signaturePizzas" -> System.out.println("\n----Signature Pizzas----");

                    }

                    for (int i = 0; i < list.size(); i++) {
                        System.out.print(i + 1 + ") " + list.get(i) + " ");
                        if (list.get(i) instanceof Pizza) {
                            System.out.println();
                            displayCurrentToppings(((Pizza) list.get(i)).getToppings());
                        }
                    }
                    System.out.println("\n0) Go Back");

                    String input = scanner.nextLine().trim();
                    if (input.matches("[^0-9]") || input.isEmpty()) { // Makes sure the input is a number
                        displayError();
                        continue;
                    }

                    int index = Integer.parseInt(input);

                    if (input.equals("0")) {
                        break;
                    } else if (!(index >= 0) || !(index <= list.size())) { // Makes sure the input is within index range
                        displayError();
                        continue;
                    }

                    item = list.get(index - 1);
                    break;
                }
                catch (Exception e){
                    System.err.println("Something Went Wrong!");
                }
            }
        }
        return item;
    }

    // Displays the items in the current order and their cost total
    // Duplicate items are printed on one line with combined cost total
    public void displayCurrentOrder(){
        if (!currentOrder.getProducts().isEmpty()) {
            System.out.println("\n----Current Order----");

            // Separates pizzas and other items into 2 separate lists
            List<Product> pizzas = currentOrder.getProducts().stream()
                    .filter(product -> product instanceof Pizza).toList();
            List<Product> extras = currentOrder.getProducts().stream()
                    .filter(product -> !(product instanceof Pizza)).toList();


            pizzas.stream()
                    // Groups pizzas by name and toppings and counts duplicates
                    .collect(Collectors.groupingBy(Product::getName,
                                    Collectors.groupingBy(product -> ((Pizza) product).getToppings(),
                                            Collectors.counting())))
                    .forEach((pizzaName,toppingsMap) -> toppingsMap
                            .forEach((toppingsList, frequency) -> {
                        BigDecimal cost = BigDecimal.ZERO;
                        Product item = null;

                        for (Product product : pizzas) {

                            // Changes the list items back to Products from their names to use their toString()
                            // Gets the cost of each item, duplicates have their cost totaled together
                            // I honestly probably don't need this part anymore, but I'm too tired to fix it right now
                            if (toppingsList.equals(((Pizza) product).getToppings()) && pizzaName.equals(((Pizza) product).getName())) {

                                cost = product.getTotal();
                                cost = cost.multiply(BigDecimal.valueOf(frequency));
                                item = product;
                            }
                        }
                        if (frequency > 1) {
                            System.out.println(item + ": X" + frequency + " $" + cost);
                            displayCurrentToppings(toppingsList);
                        } else {
                            System.out.println(item + " $" + cost);
                            displayCurrentToppings(toppingsList);
                        }
                    }));

            extras.stream()
                    .map(Product::getName)
                    .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                    .forEach((productName, frequency) -> {
                        BigDecimal cost = BigDecimal.ZERO;
                        Product item = null;

                        // Changes the list items back to Products from their names to use their toString()
                        // Gets the cost of each item, duplicates have their cost totaled together
                        for (Product product : extras) {
                            if (product.getName().equals(productName)) {

                                cost = product.getTotal();
                                cost = cost.multiply(BigDecimal.valueOf(frequency));
                                item = product;
                            }
                        }
                        if (frequency > 1) {
                            System.out.println(item + ": X" + frequency + " $" + cost);
                        } else {
                            System.out.println(item + " $" + cost);
                        }
                    });
        }
    }

    // Displays the current toppings on a pizza
    // Counts duplicate toppings on an order and prints them as one line
    public void displayCurrentToppings(List<Topping> toppings) {
        if (!toppings.isEmpty()) {
            System.out.print("    ");
            toppings.stream()
                    .map(Topping::getName).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                    .forEach((toppingName, frequency) -> {
                        if (frequency > 1) {
                            System.out.print(toppingName + " X" + frequency + " ");
                        } else {
                            System.out.print(toppingName + " ");
                        }
                    });
            System.out.println();
        }
    }

    // Small method to display common header throughout edit screens
    public void displayEditHeader(){
        System.out.println("\n----Edit----");
    }

    // Small method to display common error message
    public void displayError() throws InterruptedException {
        System.err.println("\nInvalid Input!");
        Thread.sleep(900);
    }
}
