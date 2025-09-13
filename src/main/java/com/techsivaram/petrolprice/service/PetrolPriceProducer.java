package com.techsivaram.petrolprice.service;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class PetrolPriceProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;

    public PetrolPriceProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(String topic, String message) {
        System.out.println("Producing message -> " + message);
        this.kafkaTemplate.send(topic, message);
    }
}