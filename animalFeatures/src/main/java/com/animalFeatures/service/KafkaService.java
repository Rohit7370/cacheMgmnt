package com.animalFeatures.service;

import com.animalFeatures.config.KafkaConfig;
import com.animalFeatures.entity.AnimalFeatures;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class KafkaService {
    Logger logger= LoggerFactory.getLogger(KafkaService.class);
    @Autowired
    KafkaConfig config;

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    @Autowired
    private ObjectMapper objectMapper;

    public void sendFeature(AnimalFeatures feature) {
        try {
            String json = objectMapper.writeValueAsString(feature);
            kafkaTemplate.send("animal_feature_topic", json);
        } catch (JsonProcessingException e) {
            logger.error("Failed to convert AnimalFeatures to JSON", e);
        }
    }

}

