package com.example.financeadvisor.controller;

import com.example.financeadvisor.dto.AIAdviceResponse;
import com.example.financeadvisor.service.AIAdvisorService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
@CrossOrigin(origins = "http://localhost:3000")
public class AIAdvisorController {

    private final AIAdvisorService aiAdvisorService;

    public AIAdvisorController(AIAdvisorService aiAdvisorService) {
        this.aiAdvisorService = aiAdvisorService;
    }

    @PostMapping("/advice/{userId}")
    public AIAdviceResponse getAdvice(@PathVariable Long userId) {

        String advice = aiAdvisorService.generateAdvice(userId);

        return new AIAdviceResponse(advice);
    }
}