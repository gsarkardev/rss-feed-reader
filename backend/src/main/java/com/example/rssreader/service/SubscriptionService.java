package com.example.rssreader.service;

import com.example.rssreader.model.Subscription;
import com.example.rssreader.repository.InMemorySubscriptionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubscriptionService {

    private final InMemorySubscriptionRepository repository;

    public SubscriptionService(InMemorySubscriptionRepository repository) {
        this.repository = repository;
    }

    public Subscription addSubscription(String url) {
        if (url == null || url.isBlank()) {
            throw new IllegalArgumentException("url must not be empty");
        }
        Subscription subscription = new Subscription(url);
        return repository.save(subscription);
    }

    public List<Subscription> getAllSubscriptions() {
        return repository.findAll();
    }
}
