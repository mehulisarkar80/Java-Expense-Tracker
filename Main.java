import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ExpenseManager manager = new ExpenseManager(10000.00); // Default budget: Rs. 10,000

        while (true) {
            System.out.println("\n=== Personal Expense & Budget Tracker ===");
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. View Category Summary");
            System.out.println("4. Delete Expense");
            System.out.println("5. Update Monthly Budget");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); // consume newline

                switch (choice) {
                    case 1:
                        System.out.print("Enter expense title: ");
                        String title = scanner.nextLine();
                        System.out.print("Enter category (Food, Travel, Bills, Other): ");
                        String category = scanner.nextLine();
                        System.out.print("Enter amount: ");
                        double amount = scanner.nextDouble();
                        manager.addExpense(title, category, amount);
                        break;

                    case 2:
                        manager.viewAllExpenses();
                        break;

                    case 3:
                        manager.viewCategorySummary();
                        break;

                    case 4:
                        System.out.print("Enter Expense ID to delete: ");
                        int id = scanner.nextInt();
                        manager.deleteExpense(id);
                        break;

                    case 5:
                        System.out.print("Enter new monthly budget: ");
                        double budget = scanner.nextDouble();
                        manager.setMonthlyBudget(budget);
                        System.out.println("Monthly budget updated.");
                        break;

                    case 6:
                        System.out.println("Exiting application.");
                        scanner.close();
                        return;

                    default:
                        System.out.println("Invalid choice. Please select 1 to 6.");
                }
            } catch (InvalidExpenseException e) {
                System.out.println("Validation Error: " + e.getMessage());
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter numeric values where required.");
                scanner.nextLine(); // clear invalid buffer
            }
        }
    }
}