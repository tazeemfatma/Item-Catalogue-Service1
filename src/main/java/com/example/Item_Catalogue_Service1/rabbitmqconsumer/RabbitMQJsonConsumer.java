package com.example.Item_Catalogue_Service1.rabbitmqconsumer;

import com.example.Item_Catalogue_Service1.Item;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class RabbitMQJsonConsumer {
    private static final Logger logger= LoggerFactory.getLogger(RabbitMQJsonConsumer.class);

    @RabbitListener(queues = {"${rabbitmq.json.queue.name}"})
    public void consumeJsonMessage(Item item){
        logger.info("JSON Message received -> {}", item.toString());


    }
}
