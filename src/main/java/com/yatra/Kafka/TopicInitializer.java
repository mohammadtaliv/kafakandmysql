package com.yatra.Kafka;

import com.yatra.Kafka.config.TopicManager;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class TopicInitializer implements CommandLineRunner {

    private final TopicManager topicManager;

    public TopicInitializer(TopicManager topicManager) {
        this.topicManager = topicManager;
    }

    @Override
    public void run(String... args) {
        topicManager.createTopicIfNotExists("topic1", 1, (short) 1);
        topicManager.createTopicIfNotExists("topic2", 1, (short) 1);
        topicManager.createTopicIfNotExists("topic3", 1, (short) 1);
        topicManager.createTopicIfNotExists("topic4", 1, (short) 1);
        topicManager.createTopicIfNotExists("topic5", 1, (short) 1);
    }
}
