package com.example.expense_service.controller;

import com.example.expense_service.dto.ExpenseRequest;
import com.example.expense_service.model.Expense;
import com.example.expense_service.service.ExpenseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ExpenseController {

    private final ExpenseService expenseService;

    // CREATE
    @PostMapping("/expenses")
    public ResponseEntity<Expense> add(
            @RequestBody ExpenseRequest request,
            @RequestHeader("X-User-Id") Long userId
    ) {
        request.setUserid(userId);
        return ResponseEntity.ok(expenseService.addExpense(request));
    }

    // READ
    @GetMapping("/expenses")
    public ResponseEntity<List<Expense>> getAll(
            @RequestHeader("X-User-Id") Long userId
    ) {
        return ResponseEntity.ok(expenseService.getExpenses(userId));
    }

    // UPDATE
    @PutMapping("/expenses/{id}")
    public ResponseEntity<Expense> update(
            @PathVariable Long id,
            @RequestBody ExpenseRequest request,
            @RequestHeader("X-User-Id") Long userId
    ) {
        return ResponseEntity.ok(expenseService.updateExpense(id, request, userId));
    }

    // DELETE
    @DeleteMapping("/expenses/{id}")
    public ResponseEntity<String> delete(
            @PathVariable Long id,
            @RequestHeader("X-User-Id") Long userId
    ) {
        expenseService.deleteExpense(id, userId);
        return ResponseEntity.ok("Expense deleted successfully");
    }
}
