package com.example.financeadvisor.dto;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ExpenseRequest {
    private String category;
    private Double amount;
    private String description;
    private LocalDate date;
    private Long userId;
}