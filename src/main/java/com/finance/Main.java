package com.finance;

import com.finance.model.Category;
import com.finance.model.Transaction;
import com.finance.service.FinanceManagerService;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.UUID;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final FinanceManagerService service = new FinanceManagerService();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== Personal Finance Manager ===");
            System.out.printf("Current Net Balance: $%.2f%n", service.getTotalBalance());
            System.out.println("1. Add Transaction");
            System.out.println("2. Edit Transaction");
            System.out.println("3. Delete Transaction");
            System.out.println("4. View All Transactions");
            System.out.println("5. View Summary by Category");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1": addTransaction(); break;
                    case "2": editTransaction(); break;
                    case "3": deleteTransaction(); break;
                    case "4": viewTransactions(); break;
                    case "5": viewSummary(); break;
                    case "6":
                        System.out.println("Goodbye! Data has been saved.");
                        return;
                    default:
                        System.out.println("Invalid option. Please enter a number from 1 to 6.");
                }
            } catch (Exception e) {
                System.out.println("Error processing request: " + e.getMessage());
            }
        }
    }

    private static void addTransaction() {
        Transaction t = createTransactionFromInput(UUID.randomUUID().toString().substring(0, 8));
        if (t != null) {
            service.addTransaction(t);
            System.out.println("Transaction added successfully.");
        }
    }

    private static void editTransaction() {
        viewTransactions();
        System.out.print("\nEnter the ID of the transaction to edit: ");
        String id = scanner.nextLine();
        
        System.out.println("Enter new details:");
        Transaction newDetails = createTransactionFromInput(id);
        
        if (newDetails != null) {
            if (service.editTransaction(id, newDetails)) {
                System.out.println("Transaction updated successfully.");
            } else {
                System.out.println("Transaction ID not found.");
            }
        }
    }

    private static void deleteTransaction() {
        System.out.print("Enter the ID of the transaction to delete: ");
        String id = scanner.nextLine();
        if (service.deleteTransaction(id)) {
            System.out.println("Transaction deleted successfully.");
        } else {
            System.out.println("Transaction ID not found.");
        }
    }

    private static void viewTransactions() {
        List<Transaction> transactions = service.getAllTransactions();
        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }
        System.out.println("\n--- All Transactions ---");
        for (Transaction t : transactions) {
            System.out.println(t);
        }
    }

    private static void viewSummary() {
        Map<Category, Double> summary = service.getSummaryByCategory();
        if (summary.isEmpty()) {
            System.out.println("No data available for summary.");
            return;
        }
        System.out.println("\n--- Expense & Income Summary ---");
        for (Map.Entry<Category, Double> entry : summary.entrySet()) {
            System.out.printf("%-15s : $%.2f%n", entry.getKey(), entry.getValue());
        }
    }

    private static Transaction createTransactionFromInput(String id) {
        try {
            System.out.print("Enter amount: ");
            double amount = Double.parseDouble(scanner.nextLine());

            System.out.println("Categories: FOOD, RENT, ENTERTAINMENT, UTILITIES, SALARY, TRANSPORTATION, OTHER");
            System.out.print("Enter category: ");
            Category category = Category.valueOf(scanner.nextLine().toUpperCase());

            System.out.print("Enter date (YYYY-MM-DD): ");
            LocalDate date = LocalDate.parse(scanner.nextLine());

            System.out.print("Enter description: ");
            String description = scanner.nextLine().replace(",", ""); // Prevent breaking CSV

            return new Transaction(id, amount, category, date, description);
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount format. Please enter a valid number.");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid category or date format. Date should be YYYY-MM-DD.");
        } catch (DateTimeParseException e) {
             System.out.println("Invalid date format. Date should be YYYY-MM-DD.");
        }
        return null;
    }
}
