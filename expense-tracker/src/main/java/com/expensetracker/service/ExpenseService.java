package com.expensetracker.service;

import com.expensetracker.model.Expense;
import com.expensetracker.repository.ExpenseRepository;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Service layer for managing expense business logic.
 * Provides high-level operations for expense tracking functionality.
 */
public class ExpenseService {
    private final ExpenseRepository repository;

    public ExpenseService(ExpenseRepository repository) {
        this.repository = repository;
    }

    /**
     * Adds a new expense to the tracker.
     *
     * @param amount      The amount of the expense
     * @param category    The category of the expense
     * @param date        The date of the expense
     * @param description Description of the expense
     * @return The created expense with generated ID
     */
    public Expense addExpense(double amount, String category, LocalDate date, String description) {
        Long id = repository.generateNextId();
        Expense expense = new Expense(id, amount, category, date, description);
        return repository.save(expense);
    }

    /**
     * Retrieves all expenses in the system.
     *
     * @return List of all expenses
     */
    public List<Expense> getAllExpenses() {
        return repository.findAll();
    }

    /**
     * Filters expenses by a specific category.
     *
     * @param category The category to filter by
     * @return List of expenses in the specified category
     */
    public List<Expense> getExpensesByCategory(String category) {
        return repository.findByCategory(category);
    }

    /**
     * Filters expenses within a date range.
     *
     * @param startDate Start date (inclusive)
     * @param endDate   End date (inclusive)
     * @return List of expenses within the date range
     */
    public List<Expense> getExpensesByDateRange(LocalDate startDate, LocalDate endDate) {
        return repository.findByDateRange(startDate, endDate);
    }

    /**
     * Generates a monthly summary of expenses.
     * Calculates total amount and category-wise totals for a specific month.
     *
     * @param yearMonth The year and month to generate summary for
     * @return Map containing "total" and category-wise totals
     */
    public Map<String, Double> getMonthlySummary(YearMonth yearMonth) {
        LocalDate startDate = yearMonth.atDay(1);
        LocalDate endDate = yearMonth.atEndOfMonth();
        
        List<Expense> monthlyExpenses = repository.findByDateRange(startDate, endDate);
        
        Map<String, Double> summary = new HashMap<>();
        
        // Calculate total amount
        double total = monthlyExpenses.stream()
                .mapToDouble(Expense::getAmount)
                .sum();
        summary.put("TOTAL", total);
        
        // Calculate category-wise totals
        Map<String, Double> categoryTotals = monthlyExpenses.stream()
                .collect(Collectors.groupingBy(
                        Expense::getCategory,
                        Collectors.summingDouble(Expense::getAmount)
                ));
        
        summary.putAll(categoryTotals);
        
        return summary;
    }

    /**
     * Calculates the total amount of all expenses.
     *
     * @return Total amount of all expenses
     */
    public double getTotalExpenses() {
        return repository.findAll().stream()
                .mapToDouble(Expense::getAmount)
                .sum();
    }

    /**
     * Gets all unique categories used in expenses.
     *
     * @return List of unique categories
     */
    public List<String> getAllCategories() {
        return repository.findAll().stream()
                .map(Expense::getCategory)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
    }

    /**
     * Deletes an expense by its ID.
     *
     * @param id The ID of the expense to delete
     * @return true if deleted successfully, false otherwise
     */
    public boolean deleteExpense(Long id) {
        return repository.deleteById(id);
    }
}
