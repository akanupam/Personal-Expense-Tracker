package com.expensetracker.repository;

import com.expensetracker.model.Expense;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * File-based implementation of ExpenseRepository using JSON for persistence.
 * Stores all expenses in a JSON file in the user's home directory.
 */
public class FileBasedExpenseRepository implements ExpenseRepository {
    private static final String DATA_FILE = System.getProperty("user.home") + "/expenses.json";
    private final ObjectMapper objectMapper;
    private List<Expense> expenses;

    /**
     * Initializes the repository and loads existing expenses from file.
     */
    public FileBasedExpenseRepository() {
        this.objectMapper = new ObjectMapper();
        // Register module to handle Java 8 date/time types
        this.objectMapper.registerModule(new JavaTimeModule());
        // Format dates as strings rather than timestamps
        this.objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        this.expenses = new ArrayList<>();
        loadExpenses();
    }

    /**
     * Loads expenses from the JSON file into memory.
     * Creates a new file if it doesn't exist.
     */
    private void loadExpenses() {
        File file = new File(DATA_FILE);
        if (file.exists()) {
            try {
                expenses = objectMapper.readValue(file, new TypeReference<List<Expense>>() {});
                if (expenses == null) {
                    expenses = new ArrayList<>();
                }
            } catch (IOException e) {
                System.err.println("Error loading expenses from file: " + e.getMessage());
                expenses = new ArrayList<>();
            }
        }
    }

    /**
     * Persists all expenses to the JSON file.
     */
    private void saveToFile() {
        try {
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(new File(DATA_FILE), expenses);
        } catch (IOException e) {
            System.err.println("Error saving expenses to file: " + e.getMessage());
        }
    }

    @Override
    public Expense save(Expense expense) {
        if (expense.getId() == null) {
            expense.setId(generateNextId());
        }
        
        // Check if expense with this ID already exists (for updates)
        Optional<Expense> existing = findById(expense.getId());
        if (existing.isPresent()) {
            expenses.remove(existing.get());
        }
        
        expenses.add(expense);
        saveToFile();
        return expense;
    }

    @Override
    public List<Expense> findAll() {
        return new ArrayList<>(expenses);
    }

    @Override
    public Optional<Expense> findById(Long id) {
        return expenses.stream()
                .filter(expense -> expense.getId().equals(id))
                .findFirst();
    }

    @Override
    public List<Expense> findByCategory(String category) {
        return expenses.stream()
                .filter(expense -> expense.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }

    @Override
    public List<Expense> findByDateRange(LocalDate startDate, LocalDate endDate) {
        return expenses.stream()
                .filter(expense -> !expense.getDate().isBefore(startDate) && 
                                 !expense.getDate().isAfter(endDate))
                .collect(Collectors.toList());
    }

    @Override
    public boolean deleteById(Long id) {
        boolean removed = expenses.removeIf(expense -> expense.getId().equals(id));
        if (removed) {
            saveToFile();
        }
        return removed;
    }

    @Override
    public Long generateNextId() {
        return expenses.stream()
                .mapToLong(Expense::getId)
                .max()
                .orElse(0L) + 1;
    }
}
