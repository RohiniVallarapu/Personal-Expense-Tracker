import java.util.Scanner;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.io.Console;

public class Main {
    public static void main(String[] args) {
        Console console = System.console();
        if (console == null) {
            System.out.println("Run this program from the terminal.");
            return;
        }
        String password = new String(
                console.readPassword("Enter MySQL password: "));

        try (Connection con = DatabaseConnection.getConnection(password)) {

            System.out.println("Database connected successfully!");

            Scanner sc = new Scanner(System.in);
            ExpenseManager manager = new ExpenseManager(con);
            while (true) {
                System.out.println("\n==================================");
                System.out.println("     PERSONAL EXPENSE TRACKER");
                System.out.println("==================================");
                System.out.println("1. Add Expense");
                System.out.println("2. View All Expenses");
                System.out.println("3. Delete Expense");
                System.out.println("4. Calculate Total Expenses");
                System.out.println("5. Filter by Category");
                System.out.println("6. Set Monthly Budget");
                System.out.println("7. Check Remaining Budget");
                System.out.println("8. Exit");
                System.out.println("==================================");
                System.out.println("Enter your choice: ");
                try {
                    int choice = Integer.parseInt(sc.nextLine().trim());
                    switch (choice) {
                        case 1: {
                            System.out.println("Enter category: ");
                            String category = sc.nextLine().trim();
                            System.out.println("Enter amount: ₹");
                            BigDecimal amount = new BigDecimal(sc.nextLine().trim());
                            System.out.println("Enter description: ");
                            String description = sc.nextLine().trim();
                            if (category.isEmpty()) {
                                System.out.println("Category cannot be empty.");
                                break;
                            }
                            if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                                System.out.println("Amount must be positive.");
                                break;
                            }
                            manager.addExpense(category, amount, description);
                            System.out.println("Expense added successfully.");
                            break;
                        }
                        case 2: {
                            manager.viewExpenses();
                            break;
                        }
                        case 3: {
                            System.out.println("Enter expense ID to delete: ");
                            int id = Integer.parseInt(sc.nextLine().trim());
                            manager.deleteExpense(id);
                            break;
                        }
                        case 4: {
                            BigDecimal total = manager.calculateTotal();
                            System.out.println("Total expenses: ₹" + total);
                            break;
                        }
                        case 5: {
                            System.out.println("Enter category to search: ");
                            String category = sc.nextLine().trim();
                            manager.filterByCategory(category);
                            break;
                        }
                        case 6: {
                            System.out.print("Enter monthly budget: ₹");
                            BigDecimal budget = new BigDecimal(
                                sc.nextLine().trim()
                            );
                            manager.setMonthlyBudget(budget);
                            break;
                        }
                        case 7: {
                            BigDecimal remaining = manager.getRemainingBudget();
                            if (remaining == null) {
                                System.out.println("Please set a monthly budget first.");
                            }
                            else if (remaining.compareTo(BigDecimal.ZERO) < 0) {
                            System.out.println("Budget exceeded by ₹" + remaining.abs());
                            }
                            else {
                                System.out.println("Remaining budget: ₹" + remaining);
                            }
                            break;
                        }
                        case 8:
                            System.out.println("Thank you for using Expense Tracker!");
                            sc.close();
                            return;
                        default:
                            System.out.println("Invalid choice. Enter 1 to 8.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid number.");
                }
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }

    }
}