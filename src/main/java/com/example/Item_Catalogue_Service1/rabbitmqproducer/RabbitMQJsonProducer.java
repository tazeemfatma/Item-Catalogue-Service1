package com.example.Item_Catalogue_Service1.rabbitmqproducer;

import com.example.Item_Catalogue_Service1.Item;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class RabbitMQJsonProducer {
    private static final Logger logger = LoggerFactory.getLogger(RabbitMQJsonProducer.class);

    RabbitTemplate rabbitTemplate;

    @Value("${rabbitmq.exchange.name}")
    private String exchange;

    @Value("${rabbitmq.json.routing.key}")
    private String routingKey;

    public RabbitMQJsonProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendJsonMessage(Item item){
    logger.info(String.format("JSON Message sent -> %s", item.toString()));
        rabbitTemplate.convertAndSend(exchange, routingKey, item);
         }

}
