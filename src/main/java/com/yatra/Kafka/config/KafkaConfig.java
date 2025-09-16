package com.yatra.Kafka.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaConfig {

    @Bean
    public NewTopic topic1() {
        return new NewTopic("topic1", 1, (short) 1);
    }

    @Bean
    public NewTopic topic2() {
        return new NewTopic("topic2", 1, (short) 1);
    }

    @Bean
    public NewTopic topic3() {
        return new NewTopic("topic3", 1, (short) 1);
    }

    @Bean
    public NewTopic topic4() {
        return new NewTopic("topic4", 1, (short) 1);
    }

    @Bean
    public NewTopic topic5() {
        return new NewTopic("topic5", 1, (short) 1);
    }
}
