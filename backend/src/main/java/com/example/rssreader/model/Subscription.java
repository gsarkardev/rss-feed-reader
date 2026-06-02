package com.example.rssreader.model;

import java.time.Instant;
import java.util.UUID;

public class Subscription {

    private UUID id;
    private String url;
    private Instant addedAt;

    public Subscription() {
    }

    public Subscription(String url) {
        this.id = UUID.randomUUID();
        this.url = url;
        this.addedAt = Instant.now();
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public Instant getAddedAt() {
        return addedAt;
    }

    public void setAddedAt(Instant addedAt) {
        this.addedAt = addedAt;
    }
}
