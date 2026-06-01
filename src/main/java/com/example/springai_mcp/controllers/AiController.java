package com.example.springai_mcp.controllers;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AiController {

    private ChatClient _chatClient;

    public AiController(ChatClient.Builder chatClientBuilder , ToolCallbackProvider toolCallbackProvider) {

        this._chatClient = chatClientBuilder
                .defaultToolCallbacks(toolCallbackProvider)
                .defaultAdvisors(new SimpleLoggerAdvisor())
                .build();
    }

    @GetMapping("/chat")
    public ResponseEntity<String> chat(@RequestParam("query") String query)
    {
        String chatBotResponse =  this._chatClient.prompt()
            .system("You are a AI powered Assistant")
            .user(query)
            .call()
            .content();

        return ResponseEntity.ok(chatBotResponse);
    }
}
