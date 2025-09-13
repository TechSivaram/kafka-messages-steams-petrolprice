package com.techsivaram.petrolprice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.techsivaram.petrolprice.service.PetrolPriceProducer;

@RestController
@RequestMapping("/api/petrol")
public class PetrolPriceController {

    private final PetrolPriceProducer producer;

    public PetrolPriceController(PetrolPriceProducer producer) {
        this.producer = producer;
    }

    @GetMapping("/publish")
    public String publishPrice(@RequestParam("price") String price) {
        String topic = "petrol-price-topic";
        String message = "Live petrol price: $" + price;
        producer.sendMessage(topic, message);
        return "Published price to Kafka: " + price;
    }
}