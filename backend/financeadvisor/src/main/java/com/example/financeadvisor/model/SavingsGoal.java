package com.example.financeadvisor.model;

import jakarta.persistence.*;

@Entity
@Table(name = "savings_goals")
public class SavingsGoal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double targetAmount;

    @OneToOne
    @JoinColumn(name = "user_id", unique = true)
    private User user;

    public SavingsGoal() {
    }

    public SavingsGoal(Double targetAmount, User user) {
        this.targetAmount = targetAmount;
        this.user = user;
    }

    public Long getId() {
        return id;
    }

    public Double getTargetAmount() {
        return targetAmount;
    }

    public User getUser() {
        return user;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTargetAmount(Double targetAmount) {
        this.targetAmount = targetAmount;
    }

    public void setUser(User user) {
        this.user = user;
    }
}