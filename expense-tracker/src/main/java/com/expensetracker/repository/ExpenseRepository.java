package com.expensetracker.repository;

import com.expensetracker.model.Expense;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for managing expense data persistence.
 * Defines the contract for CRUD operations on expenses.
 */
public interface ExpenseRepository {
    
    /**
     * Saves a new expense to the data store.
     *
     * @param expense The expense to save
     * @return The saved expense with generated ID
     */
    Expense save(Expense expense);

    /**
     * Retrieves all expenses from the data store.
     *
     * @return List of all expenses
     */
    List<Expense> findAll();

    /**
     * Finds an expense by its unique identifier.
     *
     * @param id The expense ID
     * @return Optional containing the expense if found
     */
    Optional<Expense> findById(Long id);

    /**
     * Filters expenses by category.
     *
     * @param category The category to filter by
     * @return List of expenses in the specified category
     */
    List<Expense> findByCategory(String category);

    /**
     * Filters expenses within a date range.
     *
     * @param startDate The start date (inclusive)
     * @param endDate   The end date (inclusive)
     * @return List of expenses within the date range
     */
    List<Expense> findByDateRange(LocalDate startDate, LocalDate endDate);

    /**
     * Deletes an expense by its ID.
     *
     * @param id The expense ID to delete
     * @return true if deleted successfully, false otherwise
     */
    boolean deleteById(Long id);

    /**
     * Generates the next available ID for a new expense.
     *
     * @return The next ID
     */
    Long generateNextId();
}
