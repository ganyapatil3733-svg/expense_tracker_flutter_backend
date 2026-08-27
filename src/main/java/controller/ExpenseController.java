package com.example.expensetrackerbackend.controller;

import com.example.expensetrackerbackend.entity.Expense;
import com.example.expensetrackerbackend.service.ExpenseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expenses")
@CrossOrigin(origins = "*")
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(
            ExpenseService expenseService) {

        this.expenseService = expenseService;
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<List<Expense>> getAllExpenses() {

        return ResponseEntity.ok(
                expenseService.getAllExpenses()
        );
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Expense> getExpenseById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                expenseService.getExpenseById(id)
        );
    }

    // ADD
    @PostMapping
    public ResponseEntity<Expense> addExpense(
            @RequestBody Expense expense) {

        return ResponseEntity.status(
                HttpStatus.CREATED
        ).body(
                expenseService.addExpense(expense)
        );
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Expense> updateExpense(
            @PathVariable Long id,
            @RequestBody Expense expense) {

        return ResponseEntity.ok(
                expenseService.updateExpense(
                        id,
                        expense
                )
        );
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteExpense(
            @PathVariable Long id) {

        expenseService.deleteExpense(id);

        return ResponseEntity.ok(
                "Expense deleted successfully"
        );
    }

    // SEARCH
    @GetMapping("/search")
    public ResponseEntity<List<Expense>> searchExpenses(
            @RequestParam String keyword) {

        return ResponseEntity.ok(
                expenseService.searchExpenses(
                        keyword
                )
        );
    }

    // CATEGORY
    @GetMapping("/category/{category}")
    public ResponseEntity<List<Expense>> getByCategory(
            @PathVariable String category) {

        return ResponseEntity.ok(
                expenseService.getByCategory(
                        category
                )
        );
    }
}