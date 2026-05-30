package com.example.financeadvisor.dto;

public class AIAdviceResponse {

    private String advice;

    public AIAdviceResponse() {}

    public AIAdviceResponse(String advice) {
        this.advice = advice;
    }

    public String getAdvice() {
        return advice;
    }

    public void setAdvice(String advice) {
        this.advice = advice;
    }
}