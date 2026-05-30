package com.example.financeadvisor.dto;
import lombok.Data;

@Data
public class UserRequest {
    private String name;
    private String email;
    private String password;
    private Double monthlyIncome;
}