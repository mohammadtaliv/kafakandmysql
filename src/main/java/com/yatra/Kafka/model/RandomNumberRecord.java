package com.yatra.Kafka.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class RandomNumberRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String topic;

    private int number;

    private LocalDateTime createdAt = LocalDateTime.now();

    // ✅ Getters
    public Long getId() {
        return id;
    }

    public String getTopic() {
        return topic;
    }

    public int getNumber() {
        return number;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    // ✅ Setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
