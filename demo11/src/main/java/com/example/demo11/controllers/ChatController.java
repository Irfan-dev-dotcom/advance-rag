package com.example.demo11.controllers;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ai")
public class ChatController {

    private  ChatClient googleChatClient;
    private  ChatClient ollamaChatClient;

    public ChatController(ChatClient googleChatClient, ChatClient ollamaChatClient) {
        this.googleChatClient = googleChatClient;
        this.ollamaChatClient = ollamaChatClient;
    }

    @GetMapping("/chat")
    public ResponseEntity<String> chat(@RequestParam String q) {
        String result = this.googleChatClient
                .prompt(q)
                .call()
                .content();

        return ResponseEntity.ok(result);
    }
}