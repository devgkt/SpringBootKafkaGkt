package com.gkt.kafka.consumer.controllers;

import com.gkt.kafka.consumer.MessageRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/messages")
public class KafkaMessageController {

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    //public KafkaMessageController(KafkaTemplate<String, String> kafkaTemplate) {
     //   this.kafkaTemplate = kafkaTemplate;
    //}

    //example: http:localhost:8080/api/v1/messages POST
    //request { "message"="api with kafka"}
    @PostMapping
    public void publish(@RequestBody MessageRequest request){
        kafkaTemplate.send("gkt-topic-2", request.message());
    }
}
