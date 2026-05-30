package com.example.financeadvisor.controller;

import com.example.financeadvisor.dto.SavingsGoalRequest;
import com.example.financeadvisor.dto.SavingsGoalResponse;
import com.example.financeadvisor.service.SavingsGoalService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/savings-goals")
@CrossOrigin(origins = "http://localhost:3000")
public class SavingsGoalController {

    private final SavingsGoalService savingsGoalService;

    public SavingsGoalController(SavingsGoalService savingsGoalService) {
        this.savingsGoalService = savingsGoalService;
    }

    @GetMapping("/user/{userId}")
    public SavingsGoalResponse getGoalByUser(@PathVariable Long userId) {
        return savingsGoalService.getGoalByUserId(userId);
    }

    @PostMapping
    public SavingsGoalResponse saveOrUpdateGoal(@RequestBody SavingsGoalRequest request) {
        return savingsGoalService.saveOrUpdateGoal(request);
    }
}