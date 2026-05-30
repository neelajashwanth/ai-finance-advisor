package com.example.financeadvisor.dto;

public class LoginResponse {
    private Long id;
    private String name;
    private String email;
    private Double monthlyIncome;
    private String message;

    public LoginResponse() {
    }

    public LoginResponse(Long id, String name, String email, Double monthlyIncome, String message) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.monthlyIncome = monthlyIncome;
        this.message = message;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public Double getMonthlyIncome() {
        return monthlyIncome;
    }

    public String getMessage() {
        return message;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setMonthlyIncome(Double monthlyIncome) {
        this.monthlyIncome = monthlyIncome;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}