package com.example.day1.controller;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;



@RestController
@RequestMapping("/api/ai")
public class AiController {
    private final ChatClient chatClient;
    private final ChatClient chatClientWithMemory;

    public AiController (
            @Qualifier("simplechatclient") ChatClient chatClient,
            @Qualifier("memorychatclient") ChatClient chatClientWithMemory ){
        this.chatClient = chatClient;
        this.chatClientWithMemory = chatClientWithMemory;
    }
    @GetMapping("/chat-simple")
    public String chat(@RequestParam String message){
        return chatClient.prompt()
                .user(message)
                .call()
                .content();
    }

    @GetMapping(value = "/chat-memory-stream",produces = "text/plain;charset=UTF-8")
    public Flux<String> chatStream(
            @RequestParam String sessionId,
            @RequestParam String message){
        return chatClientWithMemory.prompt()
                .user(message)
                .advisors(a-> a.param("chat_memory_conversation_id", sessionId))
                .stream().content();

    }
}
