package com.techsivaram.petrolprice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafkaStreams;

@SpringBootApplication
@EnableKafkaStreams
public class PetrolpriceApplication {

	public static void main(String[] args) {
		SpringApplication.run(PetrolpriceApplication.class, args);
	}

}
