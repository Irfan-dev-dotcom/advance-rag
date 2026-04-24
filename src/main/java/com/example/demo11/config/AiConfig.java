package com.example.demo11.config;

import com.example.demo11.advisors.TokenPrintAdvisor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.google.genai.GoogleGenAiChatOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class AiConfig {

    private static final Logger logger = LoggerFactory.getLogger(AiConfig.class);

    @Bean
    public ChatClient chatClient(ChatClient.Builder builder) {

        return builder
                .defaultAdvisors(
                        new SimpleLoggerAdvisor(),
                        new TokenPrintAdvisor()
                        // Add SafeGuardAdvisor only if properly configured
                        // new SafeGuardAdvisor(List.of("violence", "hate"))
                )
                .defaultSystem("You are a helpful coding assistant. You are an expert in Java and Spring Boot.")
                .defaultOptions(
                        GoogleGenAiChatOptions.builder()
                                .model("gemini-1.5-flash") // ✅ Correct Google model
                                .temperature(0.3)
                                .maxOutputTokens(200) // ✅ correct method name
                                .build()
                )
                .build();
    }
}