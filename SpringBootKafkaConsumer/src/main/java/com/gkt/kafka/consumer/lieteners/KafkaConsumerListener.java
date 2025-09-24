package com.gkt.kafka.consumer.lieteners;

import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.KafkaListener;


@Configuration
public class KafkaConsumerListener {
    private Logger LOGGER = LoggerFactory.getLogger(KafkaConsumerListener.class);

    //groupId, can have more listeners, implies to change it to be unique
    @KafkaListener(topics = {"gkt-topic-2"}, groupId = "my-group-id")
    public void listener(String message){
        LOGGER.info("Message received: {}", message);
    }
}
