package com.yatra.Kafka.service;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class KafkaProducerService {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final Random random = new Random();

    public KafkaProducerService(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Scheduled(fixedRate = 5000)
    public void produce() {
        int number = 100000 + random.nextInt(900000); // 6-digit
        String topic = getTopicForNumber(number);
        kafkaTemplate.send(topic, String.valueOf(number));
        System.out.printf("Produced: %d → %s%n", number, topic);
    }

    private String getTopicForNumber(int value) {
        if (value <= 200000) return "topic1";
        else if (value <= 400000) return "topic2";
        else if (value <= 600000) return "topic3";
        else if (value <= 800000) return "topic4";
        else return "topic5";
    }
}
