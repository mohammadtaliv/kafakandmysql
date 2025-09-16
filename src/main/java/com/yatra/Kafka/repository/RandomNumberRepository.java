package com.yatra.Kafka.repository;

import com.yatra.Kafka.model.RandomNumberRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RandomNumberRepository extends JpaRepository<RandomNumberRecord, Long> {}


