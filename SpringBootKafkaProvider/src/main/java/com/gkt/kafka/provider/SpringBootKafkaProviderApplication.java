package com.gkt.kafka.provider;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.core.KafkaTemplate;

@SpringBootApplication
public class SpringBootKafkaProviderApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootKafkaProviderApplication.class, args);
	}

	@Bean//will run after the application starts
	CommandLineRunner init(KafkaTemplate<String, String> kafkaTemplate){
		return args ->{
			//envia mensaje al topic especificado
			System.out.println("---Sending message to Kafka");
			kafkaTemplate.send("gkt-topic-2", "Mensaje a kafka topic v2");
		};
	}
}
