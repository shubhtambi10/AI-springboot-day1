package com.example.day1.controller;

import com.example.day1.service.VectorStoreService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/vector")
public class VectorController {
    private final VectorStoreService vectorStoreService;

    public VectorController(VectorStoreService vectorStoreService){
        this.vectorStoreService = vectorStoreService;
    }

    @PostMapping("/add")
    public String add(@RequestParam String text){
        vectorStoreService.save(text);
        return "Stored";
    }
}
