package com.yatra.Kafka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class KafkaAppApplication {
    public static void main(String[] args) {
        SpringApplication.run(KafkaAppApplication.class, args);
    }
}
