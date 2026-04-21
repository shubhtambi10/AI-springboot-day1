package com.example.day1.controller;

import com.example.day1.service.VectorStoreService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

import java.util.List;

@RestController
@RequestMapping("/api/rag")
public class RAGController {
    private final VectorStoreService vectorStoreService;
    private final ChatClient chatClient;
    private final Logger logger = LogManager.getLogger(RAGController.class);
    public RAGController(VectorStoreService vectorStoreService, @Qualifier("memorychatclient") ChatClient chatClient){
        this.vectorStoreService = vectorStoreService;
        this.chatClient = chatClient;
    }
    @GetMapping
    public Flux<String> chat(@RequestParam String message, @RequestParam String sessionId){
        List<String> context = vectorStoreService.search(message);
        context = context.stream().filter(c -> c.length() > 20).toList();
        String combinedContext = "";
        var system = """
                You are a highly intelligent AI assistant.                
                Guidelines:
                - Answer the user's question clearly and specifically.
                - Avoid repeating previous answers unless explicitly asked.
                - If the question is simple, give a concise answer.
                - If the question requires explanation, give structured response.
                - Use examples when helpful.
                - Use previous conversation only when relevant.
                - Use provided context ONLY if it is relevant.
                - Avoid repeating the same phrasing. Use varied language.
                
                Be natural, conversational, and helpful.
                
                """;
        if (!context.isEmpty()){
            combinedContext += "\nRelevant Context:\n "+String.join("\n", context);
        }
        logger.info("The combinedContext here is :%s", combinedContext);
        return chatClient.prompt()
                .system(system + combinedContext)
                .user(message)
                .advisors(a-> a.param("chat_memory_conversation_id", sessionId))
                .stream().content();
    }
}
