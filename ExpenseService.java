package service;

import model.Expense;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ExpenseService {

    private List<Expense> expenses = new ArrayList<>();
    private int expenseId = 1;

    public void addExpense(double amount, String category, String description) {
        Expense expense = new Expense(
                expenseId++,
                amount,
                category,
                description,
                LocalDate.now()
        );
        expenses.add(expense);
        System.out.println("Expense added successfully!\n");
    }

    public void viewAllExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses found.\n");
            return;
        }

        System.out.println("ID | Amount | Category | Description | Date");
        System.out.println("-------------------------------------------");

        for (Expense e : expenses) {
            System.out.println(
                    e.getId() + " | " +
                    e.getAmount() + " | " +
                    e.getCategory() + " | " +
                    e.getDescription() + " | " +
                    e.getDate()
            );
        }
        System.out.println();
    }

    public void showTotalExpense() {
        double total = 0;
        for (Expense e : expenses) {
            total += e.getAmount();
        }
        System.out.println("Total Expense: " + total + "\n");
    }

    public void filterByCategory(String category) {
        boolean found = false;

        for (Expense e : expenses) {
            if (e.getCategory().equalsIgnoreCase(category)) {
                if (!found) {
                    System.out.println("Expenses in category: " + category);
                    found = true;
                }
                System.out.println(
                        e.getId() + " | " +
                        e.getAmount() + " | " +
                        e.getDescription() + " | " +
                        e.getDate()
                );
            }
        }

        if (!found) {
            System.out.println("No expenses found for category: " + category);
        }
        System.out.println();
    }
}
