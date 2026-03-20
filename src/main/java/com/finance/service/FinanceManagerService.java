package com.finance.service;

import com.finance.model.Category;
import com.finance.model.Transaction;
import com.finance.util.FileHandler;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FinanceManagerService {
    private List<Transaction> transactions;

    public FinanceManagerService() {
        try {
            this.transactions = FileHandler.loadTransactions();
        } catch (IOException e) {
            System.err.println("Could not load transactions from file: " + e.getMessage());
            this.transactions = new ArrayList<>();
        }
    }

    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
        save();
    }

    public boolean editTransaction(String id, Transaction updatedTransaction) {
        for (int i = 0; i < transactions.size(); i++) {
            if (transactions.get(i).getId().equals(id)) {
                updatedTransaction.setId(id); // Ensure ID stays the same
                transactions.set(i, updatedTransaction);
                save();
                return true;
            }
        }
        return false;
    }

    public boolean deleteTransaction(String id) {
        boolean removed = transactions.removeIf(t -> t.getId().equals(id));
        if (removed) {
            save();
        }
        return removed;
    }

    public List<Transaction> getAllTransactions() {
        return new ArrayList<>(transactions); // Return a copy to prevent external modification
    }

    public Map<Category, Double> getSummaryByCategory() {
        Map<Category, Double> summary = new HashMap<>();
        for (Transaction t : transactions) {
            summary.put(t.getCategory(), summary.getOrDefault(t.getCategory(), 0.0) + t.getAmount());
        }
        return summary;
    }
    
    public double getTotalBalance() {
        double balance = 0;
        for (Transaction t : transactions) {
            if (t.getCategory() == Category.SALARY) {
                balance += t.getAmount(); // Income
            } else {
                balance -= t.getAmount(); // Expense
            }
        }
        return balance;
    }

    private void save() {
        try {
            FileHandler.saveTransactions(transactions);
        } catch (IOException e) {
            System.err.println("Error saving transactions: " + e.getMessage());
        }
    }
}
