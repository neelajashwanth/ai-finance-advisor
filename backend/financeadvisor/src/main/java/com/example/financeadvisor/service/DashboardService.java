package com.example.financeadvisor.service;

import com.example.financeadvisor.dto.DashboardResponse;
import com.example.financeadvisor.model.Expense;
import com.example.financeadvisor.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;

@Service
public class DashboardService {

    private final ExpenseRepository expenseRepository;

    public DashboardService(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    public DashboardResponse getDashboard(Long userId) {

        List<Expense> expenses = expenseRepository.findByUserId(userId);

        double total = 0;
        Map<String, Double> categoryMap = new HashMap<>();

        for (Expense e : expenses) {
            total += e.getAmount();

            categoryMap.put(
                    e.getCategory(),
                    categoryMap.getOrDefault(e.getCategory(), 0.0) + e.getAmount()
            );
        }

        LocalDate startOfMonth = LocalDate.now().withDayOfMonth(1);

        List<Expense> monthlyExpenses =
                expenseRepository.findByUserIdAndDateBetween(
                        userId,
                        startOfMonth,
                        LocalDate.now()
                );

        double monthlyTotal = monthlyExpenses
                .stream()
                .mapToDouble(Expense::getAmount)
                .sum();

        DashboardResponse response = new DashboardResponse();
        response.setTotalExpenses(total);
        response.setMonthlyExpenses(monthlyTotal);
        response.setExpensesByCategory(categoryMap);

        return response;
    }
}