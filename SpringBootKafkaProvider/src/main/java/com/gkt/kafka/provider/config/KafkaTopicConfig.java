package com.gkt.kafka.provider.config;


import org.apache.kafka.clients.admin.NewTopic;
import org.apache.kafka.common.config.TopicConfig;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class KafkaTopicConfig {
    @Bean
    public NewTopic generateTopic(){

        Map<String, String> configs = new HashMap<>();
        configs.put(TopicConfig.CLEANUP_POLICY_CONFIG, TopicConfig.CLEANUP_POLICY_DELETE);//delete: borra mensaje despues de cierto tiempo, compact: mantiene el mas actual
        configs.put(TopicConfig.RETENTION_MS_CONFIG, "86400000");//tiempo de retencio de mensajes en miliseconds, por defecto en -1=no se borran
        configs.put(TopicConfig.SEGMENT_BYTES_CONFIG, "1073741824");//tamaño maximo del segmento en el topic en bytes, ejemplo 1GB, por defecto "1073741824" 1GB
        configs.put(TopicConfig.MAX_MESSAGE_BYTES_CONFIG, "1000012");//tamaño maximo de cada mensaje en bytes, por defecto 1 MB 1024 Bytes


        return TopicBuilder.name("gkt-topic-2")
                .partitions(2)
                .replicas(1)
                .configs(configs)
                .build();
    }
}


