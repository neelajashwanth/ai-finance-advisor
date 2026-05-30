package com.example.financeadvisor.dto;

import java.time.LocalDateTime;

public class ChatHistoryResponse {

    private String sender;
    private String message;
    private LocalDateTime createdAt;

    public ChatHistoryResponse() {
    }

    public ChatHistoryResponse(String sender, String message, LocalDateTime createdAt) {
        this.sender = sender;
        this.message = message;
        this.createdAt = createdAt;
    }

    public String getSender() {
        return sender;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}