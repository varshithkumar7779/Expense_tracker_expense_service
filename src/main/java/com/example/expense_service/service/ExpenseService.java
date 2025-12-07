package com.example.expense_service.service;

import com.example.expense_service.dto.ExpenseRequest;
import com.example.expense_service.model.Expense;
import com.example.expense_service.repository.ExpenseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ExpenseService {

    private final ExpenseRepository repository;

    // CREATE
    public Expense addExpense(ExpenseRequest request) {
        Expense expense = Expense.builder()
                .userid(request.getUserid())
                .description(request.getDescription())
                .amount(request.getAmount())
                .category(request.getCategory())
                .type(request.getType())
                .date(request.getDate())
                .build();

        return repository.save(expense);
    }

    // READ (All expenses for authenticated user)
    public List<Expense> getExpenses(Long userId) {
        return repository.findByUserid(userId);
    }

    // UPDATE (Secure ownership check)
    public Expense updateExpense(Long id, ExpenseRequest request, Long userId) {
        Expense exp = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Expense not found"));

        if (!exp.getUserid().equals(userId)) {
            throw new RuntimeException("Unauthorized: Cannot edit others' expenses");
        }

        exp.setDescription(request.getDescription());
        exp.setAmount(request.getAmount());
        exp.setCategory(request.getCategory());
        exp.setType(request.getType());
        exp.setDate(request.getDate());

        return repository.save(exp);
    }

    // DELETE (Secure ownership check)
    public void deleteExpense(Long id, Long userId) {
        Expense exp = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Expense not found"));

        if (!exp.getUserid().equals(userId)) {
            throw new RuntimeException("Unauthorized: Cannot delete others' expenses");
        }

        repository.delete(exp);
    }
}
