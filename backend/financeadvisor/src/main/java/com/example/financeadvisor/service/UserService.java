package com.example.financeadvisor.service;

import com.example.financeadvisor.dto.LoginRequest;
import com.example.financeadvisor.dto.LoginResponse;
import com.example.financeadvisor.dto.UserRequest;
import com.example.financeadvisor.model.User;
import com.example.financeadvisor.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User registerUser(UserRequest request) {
        userRepository.findByEmail(request.getEmail()).ifPresent(existingUser -> {
            throw new RuntimeException("Email is already registered");
        });

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setMonthlyIncome(request.getMonthlyIncome());

        return userRepository.save(user);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public LoginResponse login(LoginRequest request) {
        User user = userRepository.findByEmailAndPassword(
                request.getEmail(),
                request.getPassword()
        ).orElseThrow(() -> new RuntimeException("Invalid email or password"));

        return new LoginResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getMonthlyIncome(),
                "Login successful"
        );
    }
}