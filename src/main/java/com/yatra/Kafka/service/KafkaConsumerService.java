package com.yatra.Kafka.service;

import com.yatra.Kafka.model.RandomNumberRecord;
import com.yatra.Kafka.repository.RandomNumberRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    private final RandomNumberRepository repository;

    public KafkaConsumerService(RandomNumberRepository repository) {
        this.repository = repository;
    }

    @KafkaListener(topics = {"topic1", "topic2", "topic3", "topic4", "topic5"})
    public void consume(String message, org.apache.kafka.clients.consumer.ConsumerRecord<?, ?> record) {
        int number = Integer.parseInt(message);

        RandomNumberRecord entity = new RandomNumberRecord();
        entity.setNumber(number);
        entity.setTopic(record.topic());

        repository.save(entity);
        System.out.printf("Consumed: %d ← %s (saved)%n", number, record.topic());
    }
}
