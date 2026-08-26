package com.example.expensetrackerbackend.repository;

import com.example.expensetrackerbackend.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {
}