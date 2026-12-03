package util;

import models.Cart;
import models.Item;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class MakeReceipt {

    public static void writeReceipt(Cart cart) {
        String filePath = "src/receipts/" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd-hh:mm")) + "recipt.txt";

        try {

            FileWriter fileWriter = new FileWriter(filePath);
            BufferedWriter bufWriter = new BufferedWriter(fileWriter);

            bufWriter.write("-- Purchase --");
            bufWriter.newLine();
            bufWriter.write("Item | price");
            bufWriter.newLine();
            bufWriter.write("Date: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm a")));
            for (Item item : cart.items()) {
                bufWriter.newLine();
                bufWriter.write(item.getName() + " | $" + item.getValue());
            }
            bufWriter.newLine();
            bufWriter.write("Total: $" + cart.CalculateTotalCost().toString());
            bufWriter.close();
        } catch (IOException e) {
            System.out.println("Could not save." + e);
        }
    }
}
