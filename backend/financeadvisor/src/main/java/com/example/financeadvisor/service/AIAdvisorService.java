package com.example.financeadvisor.service;

import com.example.financeadvisor.model.Expense;
import com.example.financeadvisor.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AIAdvisorService {

    private final ExpenseRepository expenseRepository;

    public AIAdvisorService(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    public String generateAdvice(Long userId) {

        List<Expense> expenses = expenseRepository.findByUserId(userId);

        Map<String, Double> categoryTotals = new HashMap<>();

        for (Expense e : expenses) {
            categoryTotals.put(
                    e.getCategory(),
                    categoryTotals.getOrDefault(e.getCategory(), 0.0) + e.getAmount()
            );
        }

        String advice = "Your spending looks balanced.";

        for (Map.Entry<String, Double> entry : categoryTotals.entrySet()) {

            if (entry.getValue() > 1000) {
                advice = "You are spending a lot on " + entry.getKey()
                        + ". Consider reducing this expense.";
            }
        }

        return advice;
    }
}