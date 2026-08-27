package com.example.expensetrackerbackend.service;

import com.example.expensetrackerbackend.entity.Expense;
import com.example.expensetrackerbackend.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepository;

    public ExpenseService(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    // GET ALL
    public List<Expense> getAllExpenses() {
        return expenseRepository.findAll();
    }

    // GET BY ID
    public Expense getExpenseById(Long id) {
        return expenseRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Expense not found with id: " + id
                        )
                );
    }

    // ADD
    public Expense addExpense(Expense expense) {
        return expenseRepository.save(expense);
    }

    // UPDATE
    public Expense updateExpense(
            Long id,
            Expense updatedExpense) {

        Expense existingExpense =
                getExpenseById(id);

        existingExpense.setTitle(
                updatedExpense.getTitle()
        );

        existingExpense.setAmount(
                updatedExpense.getAmount()
        );

        existingExpense.setCategory(
                updatedExpense.getCategory()
        );

        existingExpense.setDate(
                updatedExpense.getDate()
        );

        return expenseRepository.save(
                existingExpense
        );
    }

    // DELETE
    public void deleteExpense(Long id) {
        if (!expenseRepository.existsById(id)) {
            throw new RuntimeException(
                    "Expense not found with id: " + id
            );
        }

        expenseRepository.deleteById(id);
    }

    // SEARCH
    public List<Expense> searchExpenses(
            String keyword) {

        return expenseRepository
                .findByTitleContainingIgnoreCase(
                        keyword
                );
    }

    // CATEGORY
    public List<Expense> getByCategory(
            String category) {

        return expenseRepository
                .findByCategoryIgnoreCase(
                        category
                );
    }
}