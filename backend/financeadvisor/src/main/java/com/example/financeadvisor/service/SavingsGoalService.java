package com.example.financeadvisor.service;

import com.example.financeadvisor.dto.SavingsGoalRequest;
import com.example.financeadvisor.dto.SavingsGoalResponse;
import com.example.financeadvisor.model.SavingsGoal;
import com.example.financeadvisor.model.User;
import com.example.financeadvisor.repository.SavingsGoalRepository;
import com.example.financeadvisor.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class SavingsGoalService {

    private final SavingsGoalRepository savingsGoalRepository;
    private final UserRepository userRepository;

    public SavingsGoalService(SavingsGoalRepository savingsGoalRepository, UserRepository userRepository) {
        this.savingsGoalRepository = savingsGoalRepository;
        this.userRepository = userRepository;
    }

    public SavingsGoalResponse getGoalByUserId(Long userId) {
        SavingsGoal goal = savingsGoalRepository.findByUserId(userId)
                .orElse(null);

        if (goal == null) {
            return new SavingsGoalResponse(null, userId, 10000.0);
        }

        return new SavingsGoalResponse(goal.getId(), goal.getUser().getId(), goal.getTargetAmount());
    }

    public SavingsGoalResponse saveOrUpdateGoal(SavingsGoalRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        SavingsGoal goal = savingsGoalRepository.findByUserId(request.getUserId())
                .orElse(new SavingsGoal());

        goal.setUser(user);
        goal.setTargetAmount(request.getTargetAmount());

        SavingsGoal saved = savingsGoalRepository.save(goal);

        return new SavingsGoalResponse(saved.getId(), saved.getUser().getId(), saved.getTargetAmount());
    }
}