package com.example.Item_Catalogue_Service1.controller;

import com.example.Item_Catalogue_Service1.Item;
import com.example.Item_Catalogue_Service1.rabbitmqproducer.RabbitMQJsonProducer;
import com.example.Item_Catalogue_Service1.rabbitmqproducer.RabbitMQProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class RabbitMQMessageController {

    @Autowired
    RabbitMQProducer rabbitMQProducer;

    @Autowired
    RabbitMQJsonProducer rabbitMQJsonProducer;

    @GetMapping("/publish")
    public ResponseEntity<String> publishMessage(@RequestParam("message") String message) {
        rabbitMQProducer.sendMessage(message);
        return ResponseEntity.ok("Message sent to RabbitMQ successfully");
    }

    @PostMapping("/publish/json")
    public ResponseEntity<String> publishJsonMessage(@RequestBody Item item) {
        rabbitMQJsonProducer.sendJsonMessage(item);
        return ResponseEntity.ok("JSON Message sent to RabbitMQ successfully");
    }
}
