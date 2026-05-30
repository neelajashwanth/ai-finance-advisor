package com.example.financeadvisor.dto;

public class SavingsGoalRequest {

    private Long userId;
    private Double targetAmount;

    public Long getUserId() {
        return userId;
    }

    public Double getTargetAmount() {
        return targetAmount;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setTargetAmount(Double targetAmount) {
        this.targetAmount = targetAmount;
    }
}