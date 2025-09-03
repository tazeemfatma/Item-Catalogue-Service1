package com.example.Item_Catalogue_Service1.controller;

import com.example.Item_Catalogue_Service1.Item;
import com.example.Item_Catalogue_Service1.kafkaproducer.JsonKafkaProducer;
import com.example.Item_Catalogue_Service1.kafkaproducer.KafkaProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/kafka")
public class KafkaMessageController {

    @Autowired
    KafkaProducer kafkaProducer;

    @Autowired
    JsonKafkaProducer jsonKafkaProducer;



    @GetMapping("/publish")
    public ResponseEntity<String> publishMessage(@RequestParam("message") String message){
        kafkaProducer.sendMessage(message);
        return ResponseEntity.ok("Message sent to Kafka topic successfully");
    }

    @PostMapping("/publish/json")
    public ResponseEntity<String> publishJsonMessage(@RequestBody Item item){
        jsonKafkaProducer.sendKafkaJsonMessage(item);
        return ResponseEntity.ok("JSON Message sent to Kafka topic successfully");
    }



}
