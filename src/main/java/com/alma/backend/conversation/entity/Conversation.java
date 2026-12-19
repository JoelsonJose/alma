package com.alma.backend.conversation.entity;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity 
@Table (name = "conversations")
public class Conversation {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;   

    @Column (nullable = false)
    private String title;

    @Column (nullable = false, updatable = false)
    private Instant createdAt;

    protected Conversation(){
    }

    public Conversation(String title) {
        this.title = title;
    }

    @PrePersist
    protected void onCreate() {
        createdAt = Instant.now();
    }

    public UUID getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}