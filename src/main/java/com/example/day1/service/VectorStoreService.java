package com.example.day1.service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VectorStoreService {
    private final JdbcTemplate jdbcTemplate;
    private final EmbeddingModel embeddingModel;
    private final Logger logger = LogManager.getLogger(VectorStoreService.class);

    public VectorStoreService(JdbcTemplate jdbcTemplate, EmbeddingModel embeddingModel){
        this.jdbcTemplate = jdbcTemplate;
        this.embeddingModel = embeddingModel;
    }
    private String toPgVector(float[] embedding){
        StringBuilder sb = new StringBuilder("[");
        for(float embed : embedding){
            sb.append(embed);
            sb.append(",");
        }
        sb.deleteCharAt(sb.length()-1);
        sb.append("]");
        logger.info("toPgVector returns : %s", sb.toString());
        return sb.toString();
    }

    public void save(String text){
        logger.info("Text : %s",text);
        float[] embedding = embeddingModel.embed(text);
        jdbcTemplate.update("INSERT INTO documents_embedding(content, embedding) " +
                "VALUES (?, ?::vector)", text, toPgVector(embedding));
    }

    public List<String> search(String query){
        float[] embedding = embeddingModel.embed(query);
        logger.info("Searching for : %s", query);
        return jdbcTemplate.query("""
                SELECT content from documents_embedding ORDER BY embedding <-> CAST(? AS vector)
                LIMIT 5""",
                (rs, rowNum) -> rs.getString("content"),toPgVector(embedding));
    }
}
