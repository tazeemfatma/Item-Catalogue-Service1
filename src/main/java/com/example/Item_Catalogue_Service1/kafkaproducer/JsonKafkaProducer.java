package com.example.Item_Catalogue_Service1.kafkaproducer;

import com.example.Item_Catalogue_Service1.Item;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

@Service
public class JsonKafkaProducer {
    private static final Logger logger = LoggerFactory.getLogger(JsonKafkaProducer.class);
    private final KafkaTemplate<String, Item> kafkaTemplate;
    @Value("${kafka.topic.json.name}")
    private String jsonTopic;

    public JsonKafkaProducer(KafkaTemplate<String, Item> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }
    public void sendKafkaJsonMessage(Item item){
        logger.info("kafka json message sent -> {}", item.toString());
        Message<Item> message= MessageBuilder.withPayload(item)
                        .setHeader(KafkaHeaders.TOPIC,jsonTopic).build();
        kafkaTemplate.send(message);

    }
}
