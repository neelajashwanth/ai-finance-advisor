package com.example.financeadvisor.controller;

import com.example.financeadvisor.dto.ChatHistoryResponse;
import com.example.financeadvisor.dto.ChatRequest;
import com.example.financeadvisor.dto.ChatResponse;
import com.example.financeadvisor.model.ChatMessage;
import com.example.financeadvisor.repository.ChatMessageRepository;
import com.example.financeadvisor.service.AIChatService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin(origins = "http://localhost:3000")
public class AIChatController {

    private final AIChatService aiChatService;
    private final ChatMessageRepository chatMessageRepository;

    public AIChatController(AIChatService aiChatService, ChatMessageRepository chatMessageRepository) {
        this.aiChatService = aiChatService;
        this.chatMessageRepository = chatMessageRepository;
    }

    @PostMapping
    public ChatResponse chat(@RequestBody ChatRequest request) {
        String reply = aiChatService.chat(request.getUserId(), request.getMessage());
        return new ChatResponse(reply);
    }

    @GetMapping("/history/{userId}")
    public List<ChatHistoryResponse> getHistory(@PathVariable Long userId) {
        List<ChatMessage> messages = chatMessageRepository.findByUserIdOrderByCreatedAtAsc(userId);

        return messages.stream()
                .map(msg -> new ChatHistoryResponse(
                        msg.getSender(),
                        msg.getMessage(),
                        msg.getCreatedAt()
                ))
                .toList();
    }
    @DeleteMapping("/history/{userId}")
    public void deleteHistory(@PathVariable Long userId) {
       List<ChatMessage> messages = chatMessageRepository.findByUserIdOrderByCreatedAtAsc(userId);
       chatMessageRepository.deleteAll(messages);
    }
}