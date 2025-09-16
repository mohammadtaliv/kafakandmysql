package com.yatra.Kafka.config;

import org.apache.kafka.clients.admin.*;
import org.apache.kafka.common.errors.TopicExistsException;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ExecutionException;

@Component
public class TopicManager {

    private final AdminClient adminClient;

    public TopicManager() {
        this.adminClient = AdminClient.create(
                Collections.singletonMap(AdminClientConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092")
        );
    }

    public void createTopicIfNotExists(String topicName, int partitions, short replicationFactor) {
        try {
            Set<String> topics = adminClient.listTopics().names().get();
            if (!topics.contains(topicName)) {
                NewTopic topic = new NewTopic(topicName, partitions, replicationFactor);
                adminClient.createTopics(Collections.singletonList(topic)).all().get();
                System.out.printf("✅ Created topic: %s%n", topicName);
            } else {
                System.out.printf("ℹ️ Topic already exists: %s%n", topicName);
            }
        } catch (ExecutionException e) {
            if (e.getCause() instanceof TopicExistsException) {
                System.out.printf("⚠️ Topic already exists (handled): %s%n", topicName);
            } else {
                e.printStackTrace();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
