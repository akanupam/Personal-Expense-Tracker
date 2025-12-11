package com.expensetracker.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDate;
import java.util.Objects;

/**
 * Represents an expense entry in the tracker.
 * Contains all necessary information about a single expense transaction.
 */
public class Expense {
    private Long id;
    private double amount;
    private String category;
    
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate date;
    
    private String description;

    // Default constructor for Jackson deserialization
    public Expense() {
    }

    /**
     * Constructs a new Expense with all fields.
     *
     * @param id          Unique identifier for the expense
     * @param amount      The monetary amount of the expense
     * @param category    The category of the expense (e.g., Food, Transport, Entertainment)
     * @param date        The date when the expense occurred
     * @param description Additional details about the expense
     */
    public Expense(Long id, double amount, String category, LocalDate date, String description) {
        this.id = id;
        this.amount = amount;
        this.category = category;
        this.date = date;
        this.description = description;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Expense expense = (Expense) o;
        return Objects.equals(id, expense.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("ID: %-5d | Date: %s | Category: %-15s | Amount: Rs.%-8.2f | Description: %s",
                id, date, category, amount, description);
    }
}
