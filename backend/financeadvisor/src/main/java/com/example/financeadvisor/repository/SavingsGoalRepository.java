package com.example.financeadvisor.repository;

import com.example.financeadvisor.model.SavingsGoal;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SavingsGoalRepository extends JpaRepository<SavingsGoal, Long> {
    Optional<SavingsGoal> findByUserId(Long userId);
}