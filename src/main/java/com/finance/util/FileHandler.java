package com.finance.util;

import com.finance.model.Category;
import com.finance.model.Transaction;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {
    private static final String FILE_NAME = "transactions.csv";

    // Write all transactions to a CSV file
    public static void saveTransactions(List<Transaction> transactions) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Transaction t : transactions) {
                // Escape commas in description simply by enclosing in quotes if needed, 
                // but for simplicity we assume no commas in description for this core java project
                writer.println(t.getId() + "," + t.getAmount() + "," + t.getCategory() + "," + t.getDate() + "," + t.getDescription());
            }
        }
    }

    // Load transactions from the CSV file
    public static List<Transaction> loadTransactions() throws IOException {
        List<Transaction> transactions = new ArrayList<>();
        File file = new File(FILE_NAME);
        
        if (!file.exists()) {
            return transactions; // Return empty list if no file exists yet
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",", 5); // Split by first 4 commas, allowing commas in description
                if (parts.length == 5) {
                    try {
                        Transaction t = new Transaction(
                                parts[0],
                                Double.parseDouble(parts[1]),
                                Category.valueOf(parts[2]),
                                LocalDate.parse(parts[3]),
                                parts[4]
                        );
                        transactions.add(t);
                    } catch (IllegalArgumentException e) {
                        System.err.println("Warning: Skipped malformed transaction line.");
                    }
                }
            }
        }
        return transactions;
    }
}
