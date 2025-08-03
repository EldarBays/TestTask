package com.example.TestTask.events.repository;

import com.example.TestTask.events.model.EventConfig;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface EventConfigRepository extends JpaRepository<EventConfig, UUID> {
}
