package com.example.expensetrackerbackend.repository;

import com.example.expensetrackerbackend.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExpenseRepository
        extends JpaRepository<Expense, Long> {

    List<Expense> findByCategoryIgnoreCase(String category);

    List<Expense> findByTitleContainingIgnoreCase(String title);
}