package main;

import service.ExpenseService;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ExpenseTrackerApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ExpenseService service = new ExpenseService();

        while (true) {
            System.out.println("========================================\r\n" + //
                                "        EXPENSE TRACKER\r\n" + //
                                "========================================\r\n" + //
                                "Small expenses matter.\r\n" + //
                                "Track them before they add up.\r\n" + //
                                "----------------------------------------\r\n");
            System.out.println("1) ADD       : Add Expense");
            System.out.println("2) VIEW      : View All Expenses");
            System.out.println("3) TOTAL     : View Total Expense");
            System.out.println("4) FILTER    : Filter by Category");
            System.out.println("5) EXIT      : Exit Application");
            System.out.print("Enter your choice: ");

            try {
                int choice = sc.nextInt();
                sc.nextLine(); 

                switch (choice) {
                    case 1:
                        System.out.print("Enter amount: ");
                        double amount = sc.nextDouble();
                        sc.nextLine();

                        if (amount <= 0) {
                            System.out.println("Amount must be greater than zero.\n");
                            break;
                        }

                        System.out.print("Enter category (Food/Travel/Education/etc): ");
                        String category = sc.nextLine();

                        System.out.print("Enter description: ");
                        String description = sc.nextLine();

                        service.addExpense(amount, category, description);
                        break;

                    case 2:
                        service.viewAllExpenses();
                        break;

                    case 3:
                        service.showTotalExpense();
                        break;

                    case 4:
                        System.out.print("Enter category to filter: ");
                        String filterCategory = sc.nextLine();
                        service.filterByCategory(filterCategory);
                        break;

                    case 5:
                        System.out.println("\nThank you for using Expense Tracker.\r\n" + //
                                                        "Remember: small savings make a big difference.\r\n");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice. Try again.\n");
                }

            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter valid data.\n");
                sc.nextLine(); 
            }
        }
    }
}
