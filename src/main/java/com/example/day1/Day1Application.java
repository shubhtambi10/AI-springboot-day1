package com.example.day1;

import jakarta.annotation.PostConstruct;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Day1Application {

	public static void main(String[] args) {
		SpringApplication.run(Day1Application.class, args);
	}

	@Autowired
	EmbeddingModel embeddingModel;

	@PostConstruct
	public void testEmbedding() {
		System.out.println(embeddingModel.embed("hello"));
	}

}
