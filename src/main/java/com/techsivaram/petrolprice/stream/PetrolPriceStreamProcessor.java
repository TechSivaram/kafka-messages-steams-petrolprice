package com.techsivaram.petrolprice.stream;

import org.apache.kafka.streams.StreamsBuilder;
import org.apache.kafka.streams.kstream.KStream;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PetrolPriceStreamProcessor {

    private static final String INPUT_TOPIC = "petrol-price-topic";
    private static final String OUTPUT_TOPIC = "processed-prices-topic";

    @Autowired
    public void process(StreamsBuilder streamsBuilder) {
        // Create a KStream from the input topic
        KStream<String, String> petrolPriceStream = streamsBuilder.stream(INPUT_TOPIC);
        
        // Transform the stream to extract just the price
        KStream<String, String> processedPriceStream = petrolPriceStream
            .mapValues(message -> {
                // Assuming message is "Live petrol price: $95.50"
                return message.replaceAll("Live petrol price: \\$", "");
            });

        // Send the processed stream to the output topic
        processedPriceStream.to(OUTPUT_TOPIC);
    }
}