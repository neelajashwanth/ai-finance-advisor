package com.example.financeadvisor.dto;

public class SavingsGoalResponse {

    private Long id;
    private Long userId;
    private Double targetAmount;

    public SavingsGoalResponse() {
    }

    public SavingsGoalResponse(Long id, Long userId, Double targetAmount) {
        this.id = id;
        this.userId = userId;
        this.targetAmount = targetAmount;
    }

    public Long getId() {
        return id;
    }

    public Long getUserId() {
        return userId;
    }

    public Double getTargetAmount() {
        return targetAmount;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setTargetAmount(Double targetAmount) {
        this.targetAmount = targetAmount;
    }
}