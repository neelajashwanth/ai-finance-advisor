package com.example.financeadvisor.service;

import com.example.financeadvisor.model.ChatMessage;
import com.example.financeadvisor.model.Expense;
import com.example.financeadvisor.repository.ChatMessageRepository;
import com.example.financeadvisor.repository.ExpenseRepository;
import com.openai.client.OpenAIClient;
import com.openai.models.ChatModel;
import com.openai.models.chat.completions.ChatCompletion;
import com.openai.models.chat.completions.ChatCompletionCreateParams;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class AIChatService {

    private final ExpenseRepository expenseRepository;
    private final ChatMessageRepository chatMessageRepository;
    private final OpenAIClient openAIClient;

    public AIChatService(
            ExpenseRepository expenseRepository,
            ChatMessageRepository chatMessageRepository,
            OpenAIClient openAIClient
    ) {
        this.expenseRepository = expenseRepository;
        this.chatMessageRepository = chatMessageRepository;
        this.openAIClient = openAIClient;
    }

    public String chat(Long userId, String message) {
        try {
            chatMessageRepository.save(
                    new ChatMessage(userId, "user", message, LocalDateTime.now())
            );

            List<Expense> expenses = expenseRepository.findByUserId(userId);

            if (expenses == null || expenses.isEmpty()) {
                String noDataReply = "No expenses found for this user yet. Please add some expenses first.";
                chatMessageRepository.save(
                        new ChatMessage(userId, "bot", noDataReply, LocalDateTime.now())
                );
                return noDataReply;
            }

            double total = expenses.stream()
                    .mapToDouble(Expense::getAmount)
                    .sum();

            Map<String, Double> byCategory = expenses.stream()
                    .collect(Collectors.groupingBy(
                            Expense::getCategory,
                            Collectors.summingDouble(Expense::getAmount)
                    ));

            String financeContext = """
                    You are a helpful AI personal finance advisor.
                    Give short, practical, beginner-friendly advice.
                    Use Indian Rupees (₹).
                    Do not invent transactions.

                    User financial data:
                    Total spending: ₹%s
                    Spending by category: %s

                    User question:
                    %s
                    """.formatted(total, byCategory, message);

            ChatCompletionCreateParams params = ChatCompletionCreateParams.builder()
                    .addUserMessage(financeContext)
                    .model(ChatModel.GPT_5_2)
                    .build();

            ChatCompletion completion = openAIClient.chat().completions().create(params);

            String reply = completion.choices().stream()
                    .findFirst()
                    .flatMap(choice -> choice.message().content())
                    .orElse("I could not generate a reply right now.");

            chatMessageRepository.save(
                    new ChatMessage(userId, "bot", reply, LocalDateTime.now())
            );

            return reply;

        } catch (Exception e) {
            e.printStackTrace();
            String errorReply = "Error while generating AI response: " + e.getMessage();

            chatMessageRepository.save(
                    new ChatMessage(userId, "bot", errorReply, LocalDateTime.now())
            );

            return errorReply;
        }
    }
}