import java.io.*;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.*;

public class ExpenseManager {
    private List<Expense> expenses;
    private double monthlyBudget;
    private int nextId;
    private static final String FILE_NAME = "expenses.csv";

    public ExpenseManager(double monthlyBudget) {
        this.expenses = new ArrayList<>();
        this.monthlyBudget = monthlyBudget;
        this.nextId = 1;
        loadFromFile();
    }

    public void setMonthlyBudget(double monthlyBudget) throws InvalidExpenseException {
        if (monthlyBudget <= 0) {
            throw new InvalidExpenseException("Budget must be greater than zero.");
        }
        this.monthlyBudget = monthlyBudget;
    }

    public void addExpense(String title, String category, double amount) throws InvalidExpenseException {
        if (title == null || title.trim().isEmpty()) {
            throw new InvalidExpenseException("Expense title cannot be empty.");
        }
        if (amount <= 0) {
            throw new InvalidExpenseException("Expense amount must be greater than zero.");
        }

        Expense expense = new Expense(nextId++, title.trim(), category.trim(), amount, LocalDate.now());
        expenses.add(expense);
        saveToFile();
        System.out.println("Expense added successfully.");

        double total = getTotalExpenses();
        if (total > monthlyBudget) {
            System.out.printf("ALERT: Total spending (Rs. %.2f) has exceeded your monthly budget (Rs. %.2f)!%n",
                    total, monthlyBudget);
        }
    }

    public void viewAllExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses recorded yet.");
            return;
        }
        System.out.println("\n---------------------------------------------------------------------");
        for (Expense e : expenses) {
            System.out.println(e);
        }
        System.out.println("---------------------------------------------------------------------");
        System.out.printf("Total Spent: Rs. %.2f / Budget: Rs. %.2f%n", getTotalExpenses(), monthlyBudget);
    }

    public void viewCategorySummary() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses available for summary.");
            return;
        }
        Map<String, Double> summary = new HashMap<>();
        for (Expense e : expenses) {
            summary.put(e.getCategory(), summary.getOrDefault(e.getCategory(), 0.0) + e.getAmount());
        }

        System.out.println("\n--- Spending by Category ---");
        for (Map.Entry<String, Double> entry : summary.entrySet()) {
            System.out.printf("%-15s : Rs. %.2f%n", entry.getKey(), entry.getValue());
        }
    }

    public void deleteExpense(int id) {
        boolean removed = expenses.removeIf(e -> e.getId() == id);
        if (removed) {
            saveToFile();
            System.out.println("Expense ID " + id + " deleted.");
        } else {
            System.out.println("Expense ID not found.");
        }
    }

    public double getTotalExpenses() {
        double sum = 0;
        for (Expense e : expenses) {
            sum += e.getAmount();
        }
        return sum;
    }

    private void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Expense e : expenses) {
                writer.write(e.toCSV());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving expenses: " + e.getMessage());
        }
    }

    private void loadFromFile() {
        Path path = Paths.get(FILE_NAME);
        if (!Files.exists(path)) {
            return;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    Expense e = Expense.fromCSV(line);
                    expenses.add(e);
                    if (e.getId() >= nextId) {
                        nextId = e.getId() + 1;
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading saved expenses: " + e.getMessage());
        }
    }
}