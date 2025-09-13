package com.techsivaram.petrolprice.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class PetrolPriceConsumer {

    @KafkaListener(topics = "petrol-price-topic", groupId = "petrol-price-group")
    public void consume(String message) {
        System.out.println("Consumed message <- " + message);
        // Here you can do more with the message, like displaying it in a UI.
    }
}