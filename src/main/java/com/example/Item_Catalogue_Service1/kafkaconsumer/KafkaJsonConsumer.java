package com.example.Item_Catalogue_Service1.kafkaconsumer;

import com.example.Item_Catalogue_Service1.Item;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaJsonConsumer {
    private static final Logger logger= LoggerFactory.getLogger(KafkaJsonConsumer.class);

    @KafkaListener(topics = {"${kafka.topic.json.name}"}, groupId = "${spring.kafka.consumer.group-id}")
    public void consumeKafkaJsonMessage(Item item){
        logger.info("JSON Message received -> {}", item.toString());
    }
}
