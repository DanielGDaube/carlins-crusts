package com.pluralsight.services;

import com.pluralsight.models.Order;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;

public class ReceiptWriter {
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
    public void writeReceipt(String fileName) throws IOException {
        File folder = new File("receipts");
        File file = new File(folder,fileName);

        BufferedWriter receiptWriter = new BufferedWriter(new FileWriter(file));

        receiptWriter.write("Order Placed On " + LocalDate.now() + " " + LocalTime.now() + "\n");
        receiptWriter.write(currentOrder.getProducts().toString());
        receiptWriter.write("\nYour Total Is: $");
        receiptWriter.write(currentOrder.getTotal().toString());
        receiptWriter.write("\nThank You For Choosing Carlin's Crusts");

        receiptWriter.close();
    }
}
