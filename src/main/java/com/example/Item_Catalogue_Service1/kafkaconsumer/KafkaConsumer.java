package com.example.Item_Catalogue_Service1.kafkaconsumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumer {
    private static final Logger logger = LoggerFactory.getLogger(KafkaConsumer.class);
   /* @Value("${kafka.topic.name}")
    private String topic;

    @Value("${spring.kafka.consumer.group-id}")
    private String groupId;*/

    @KafkaListener(topics = {"${kafka.topic.name}"}, groupId = "${spring.kafka.consumer.group-id}")
    public void consume(String message){
        logger.info("kafka message received -> {}", message);

    }
}
