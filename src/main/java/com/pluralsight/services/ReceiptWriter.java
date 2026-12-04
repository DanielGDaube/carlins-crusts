package com.pluralsight.services;

import com.pluralsight.models.Order;
import com.pluralsight.models.products.Pizza;
import com.pluralsight.models.products.Product;
import com.pluralsight.models.toppings.Topping;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class ReceiptWriter {
    private static final String DATETIME_PATTERN = "yyyyMMdd-HHmmss";

    private static final DateTimeFormatter DATETIME_FMT = DateTimeFormatter.ofPattern(DATETIME_PATTERN);

    // 1 private field
    private Order currentOrder;

    // Constructor
    public ReceiptWriter(Order currentOrder) {
        this.currentOrder = currentOrder;
    }

    // Getter
    public Order getCurrentOrder() {return currentOrder;}

    // Writes a receipt with every order item and price
    // File name is date and time when the receipt was written
    public void writeReceipt() throws IOException {
        // Uses the current date and time to create the receipt file name
        String fileName = LocalDateTime.now().format(DATETIME_FMT);
        fileName = fileName + ".txt";

        File folder = new File("receipts");
        File file = new File(folder,fileName);

        BufferedWriter receiptWriter = new BufferedWriter(new FileWriter(file));


        receiptWriter.write("-------RECEIPT-------\n");
        receiptWriter.write("Order Placed On " + LocalDate.now() + " " + LocalTime.now() + "\n");
        receiptWriter.write("------------------------\n");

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
                            try{
                            if (frequency > 1) {
                                receiptWriter.write(item + ": X" + frequency + " $" + cost);
                                writePizzaToppings(toppingsList,receiptWriter);
                            } else {
                                receiptWriter.write(item + " $" + cost);
                                writePizzaToppings(toppingsList,receiptWriter);
                            }
                            }
                            catch (Exception e){
                                System.err.println("Something Went Wrong!");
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
                    try {
                    if (frequency > 1) {
                        receiptWriter.write(item + ": X" + frequency + " $" + cost);
                    } else {
                        receiptWriter.write(item + " $" + cost);
                    }
                        receiptWriter.write("\n");
                    }
                    catch (Exception e){
                        System.err.println("Something Went Wrong!");
                    }
                });
        receiptWriter.write("\n-------TOTAL-------\n$");
        receiptWriter.write(currentOrder.getTotal().toString());

        receiptWriter.close();
    }

    public void writePizzaToppings(List<Topping> toppings, BufferedWriter receiptWriter) throws IOException {
        if (!toppings.isEmpty()) {
            receiptWriter.write("    ");
            toppings.stream()
                    .map(Topping::getName).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                    .forEach((toppingName, frequency) -> {
                        try {
                            if (frequency > 1) {
                                receiptWriter.write(toppingName + " X" + frequency + " ");
                            } else {
                                receiptWriter.write(toppingName + " ");
                            }
                        }
                        catch (Exception e){
                            System.err.println("Something Went Wrong!");
                        }
                    });
            receiptWriter.write("\n");
        }
    }
}
