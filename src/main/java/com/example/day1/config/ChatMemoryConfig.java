package com.example.day1.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.InMemoryChatMemory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatMemoryConfig {
    @Bean
    public ChatMemory chatMemory(){
        return new InMemoryChatMemory();
    }

    @Bean("memorychatclient")
    public ChatClient chatClientwithMemory(ChatClient.Builder builder, ChatMemory chatMemory){
        return builder.defaultAdvisors(
                new org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor(chatMemory))
                .build();
    }
}
