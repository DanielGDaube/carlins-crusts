package com.pluralsight;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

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

        receiptWriter.write(currentOrder.getProducts().toString());

        receiptWriter.close();
    }
}
