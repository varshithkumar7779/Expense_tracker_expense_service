package com.example.expense_service.dto;

import lombok.Data;

import java.util.Date;

@Data
public class ExpenseRequest {
    private Long userid;
    private String description;
    private Double amount;
    private String category;
    private String type;
    private Date date;
}
