package com.example.Item_Catalogue_Service1.kafkaconfig;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig {

    @Value("${kafka.topic.name}")
    private String topic;

    @Value("${kafka.topic.json.name}")
    private String jsonTopic;

    @Bean
    public NewTopic itemCatalogueTopic(){
        return TopicBuilder.name(topic)
                .build();
    }

    @Bean
    public NewTopic jsonYtemCatalogueTopic(){
        return TopicBuilder.name(jsonTopic).build();
    }

}
