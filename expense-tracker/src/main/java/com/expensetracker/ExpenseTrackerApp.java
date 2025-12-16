package com.expensetracker;

import com.expensetracker.model.Expense;
import com.expensetracker.repository.ExpenseRepository;
import com.expensetracker.repository.FileBasedExpenseRepository;
import com.expensetracker.service.ExpenseService;
import com.expensetracker.utils.DateUtils;
import com.expensetracker.utils.ValidationUtils;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
 * Main application class for the Personal Expense Tracker.
 * Provides a console-based interface for managing personal expenses.
 */
public class ExpenseTrackerApp {
    private static final Scanner scanner = new Scanner(System.in);
    private static ExpenseService expenseService;

    public static void main(String[] args) {
        // Initialize repository and service
        ExpenseRepository repository = new FileBasedExpenseRepository();
        expenseService = new ExpenseService(repository);

        System.out.println("==============================================");
        System.out.println("   PERSONAL EXPENSE TRACKER APP");
        System.out.println("==============================================\n");

        boolean running = true;
        while (running) {
            displayMenu();
            int choice = getMenuChoice();

            switch (choice) {
                case 1:
                    addExpense();
                    break;
                case 2:
                    viewAllExpenses();
                    break;
                case 3:
                    filterByCategory();
                    break;
                case 4:
                    filterByDateRange();
                    break;
                case 5:
                    generateMonthlySummary();
                    break;
                case 6:
                    running = false;
                    System.out.println("\nThank you for using Personal Expense Tracker!");
                    System.out.println("Goodbye!\n");
                    break;
                default:
                    System.out.println("\nInvalid option. Please try again.\n");
            }
        }

        scanner.close();
    }

    /**
     * Displays the main menu options.
     */
    private static void displayMenu() {
        System.out.println("==============================================");
        System.out.println("MAIN MENU");
        System.out.println("==============================================");
        System.out.println("1. Add Expense");
        System.out.println("2. View All Expenses");
        System.out.println("3. Filter by Category");
        System.out.println("4. Filter by Date Range");
        System.out.println("5. Monthly Summary");
        System.out.println("6. Exit");
        System.out.println("==============================================");
        System.out.print("Enter your choice (1-6): ");
    }

    /**
     * Gets the user's menu choice with error handling.
     *
     * @return The menu choice as an integer
     */
    private static int getMenuChoice() {
        try {
            String input = scanner.nextLine();
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    /**
     * Handles adding a new expense through user input.
     */
    private static void addExpense() {
        System.out.println("\n=== ADD NEW EXPENSE ===\n");

        // Get amount
        double amount = 0;
        boolean validAmount = false;
        while (!validAmount) {
            System.out.print("Enter amount: Rs.");
            String amountStr = scanner.nextLine();
            if (ValidationUtils.isValidDouble(amountStr)) {
                amount = Double.parseDouble(amountStr);
                if (ValidationUtils.isValidAmount(amount)) {
                    validAmount = true;
                } else {
                    System.out.println("Amount must be greater than 0. Please try again.");
                }
            } else {
                System.out.println("Invalid amount. Please enter a valid number.");
            }
        }

        // Get category
        String category = null;
        while (category == null) {
            System.out.print("Enter category (e.g., Food, Transport, Entertainment): ");
            String input = scanner.nextLine();
            if (ValidationUtils.isValidCategory(input)) {
                category = input.trim();
            } else {
                System.out.println("Category cannot be empty. Please try again.");
            }
        }

        // Get date
        LocalDate date = null;
        while (date == null) {
            System.out.print("Enter date (yyyy-MM-dd) or press Enter for today: ");
            String dateStr = scanner.nextLine().trim();
            if (dateStr.isEmpty()) {
                date = DateUtils.getCurrentDate();
            } else if (DateUtils.isValidDateFormat(dateStr)) {
                date = DateUtils.parseDate(dateStr);
            } else {
                System.out.println("Invalid date format. Please use yyyy-MM-dd format.");
            }
        }

        // Get description
        String description = null;
        while (description == null) {
            System.out.print("Enter description: ");
            String input = scanner.nextLine();
            if (ValidationUtils.isValidDescription(input)) {
                description = input.trim();
            } else {
                System.out.println("Description cannot be empty. Please try again.");
            }
        }

        // Save the expense
        Expense expense = expenseService.addExpense(amount, category, date, description);
        System.out.println("\n✓ Expense added successfully!");
        System.out.println(expense);
        System.out.println();
    }

    /**
     * Displays all expenses in the system.
     */
    private static void viewAllExpenses() {
        System.out.println("\n=== ALL EXPENSES ===\n");
        List<Expense> expenses = expenseService.getAllExpenses();

        if (expenses.isEmpty()) {
            System.out.println("No expenses found.\n");
            return;
        }

        displayExpenses(expenses);
        System.out.printf("\nTotal Expenses: Rs.%.2f\n\n", expenseService.getTotalExpenses());
    }

    /**
     * Filters and displays expenses by category.
     */
    private static void filterByCategory() {
        System.out.println("\n=== FILTER BY CATEGORY ===\n");

        // Show available categories
        List<String> categories = expenseService.getAllCategories();
        if (categories.isEmpty()) {
            System.out.println("No expenses found.\n");
            return;
        }

        System.out.println("Available categories:");
        for (String cat : categories) {
            System.out.println("  • " + cat);
        }

        System.out.print("\nEnter category to filter: ");
        String category = scanner.nextLine().trim();

        if (!ValidationUtils.isValidCategory(category)) {
            System.out.println("Invalid category.\n");
            return;
        }

        List<Expense> expenses = expenseService.getExpensesByCategory(category);

        if (expenses.isEmpty()) {
            System.out.println("No expenses found in category: " + category + "\n");
            return;
        }

        System.out.println("\nExpenses in category '" + category + "':\n");
        displayExpenses(expenses);

        double total = expenses.stream().mapToDouble(Expense::getAmount).sum();
        System.out.printf("\nTotal for category '%s': Rs.%.2f\n\n", category, total);
    }

    /**
     * Filters and displays expenses by date range.
     */
    private static void filterByDateRange() {
        System.out.println("\n=== FILTER BY DATE RANGE ===\n");

        // Get start date
        LocalDate startDate = null;
        while (startDate == null) {
            System.out.print("Enter start date (yyyy-MM-dd): ");
            String dateStr = scanner.nextLine().trim();
            if (DateUtils.isValidDateFormat(dateStr)) {
                startDate = DateUtils.parseDate(dateStr);
            } else {
                System.out.println("Invalid date format. Please use yyyy-MM-dd format.");
            }
        }

        // Get end date
        LocalDate endDate = null;
        while (endDate == null) {
            System.out.print("Enter end date (yyyy-MM-dd): ");
            String dateStr = scanner.nextLine().trim();
            if (DateUtils.isValidDateFormat(dateStr)) {
                endDate = DateUtils.parseDate(dateStr);
                if (endDate.isBefore(startDate)) {
                    System.out.println("End date cannot be before start date. Please try again.");
                    endDate = null;
                }
            } else {
                System.out.println("Invalid date format. Please use yyyy-MM-dd format.");
            }
        }

        List<Expense> expenses = expenseService.getExpensesByDateRange(startDate, endDate);

        if (expenses.isEmpty()) {
            System.out.println("\nNo expenses found in the specified date range.\n");
            return;
        }

        System.out.println("\nExpenses from " + startDate + " to " + endDate + ":\n");
        displayExpenses(expenses);

        double total = expenses.stream().mapToDouble(Expense::getAmount).sum();
        System.out.printf("\nTotal for date range: Rs.%.2f\n\n", total);
    }

    /**
     * Generates and displays a monthly summary of expenses.
     */
    private static void generateMonthlySummary() {
        System.out.println("\n=== MONTHLY SUMMARY ===\n");

        YearMonth yearMonth = null;
        while (yearMonth == null) {
            System.out.print("Enter month (yyyy-MM) or press Enter for current month: ");
            String monthStr = scanner.nextLine().trim();
            if (monthStr.isEmpty()) {
                yearMonth = DateUtils.getCurrentYearMonth();
            } else if (DateUtils.isValidMonthFormat(monthStr)) {
                yearMonth = DateUtils.parseYearMonth(monthStr);
            } else {
                System.out.println("Invalid month format. Please use yyyy-MM format.");
            }
        }

        Map<String, Double> summary = expenseService.getMonthlySummary(yearMonth);

        if (summary.isEmpty() || (summary.size() == 1 && summary.containsKey("TOTAL"))) {
            System.out.println("\nNo expenses found for " + yearMonth + "\n");
            return;
        }

        System.out.println("\n==============================================");
        System.out.println("Summary for " + yearMonth.getMonth() + " " + yearMonth.getYear());
        System.out.println("==============================================");

        // Display category-wise totals
        System.out.println("\nCategory-wise Breakdown:");
        summary.entrySet().stream()
                .filter(entry -> !entry.getKey().equals("TOTAL"))
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .forEach(entry -> System.out.printf("  %-20s : Rs.%10.2f\n", entry.getKey(), entry.getValue()));

        System.out.println("----------------------------------------------");
        System.out.printf("  %-20s : Rs.%10.2f\n", "TOTAL", summary.get("TOTAL"));
        System.out.println("==============================================\n");
    }

    /**
     * Helper method to display a list of expenses in a formatted table.
     *
     * @param expenses List of expenses to display
     */
    private static void displayExpenses(List<Expense> expenses) {
        System.out.println("--------------------------------------------------------------------------------------------------------------");
        System.out.printf("%-7s | %-12s | %-18s | %-12s | %s\n", "ID", "Date", "Category", "Amount", "Description");
        System.out.println("--------------------------------------------------------------------------------------------------------------");
        
        for (Expense expense : expenses) {
            System.out.printf("%-7d | %-12s | %-18s | Rs.%-11.2f | %s\n",
                    expense.getId(),
                    expense.getDate(),
                    expense.getCategory(),
                    expense.getAmount(),
                    expense.getDescription());
        }
        
        System.out.println("--------------------------------------------------------------------------------------------------------------");
    }
}
