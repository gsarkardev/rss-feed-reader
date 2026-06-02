package com.example.rssreader.repository;

import com.example.rssreader.model.Subscription;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemorySubscriptionRepository {

    private final ConcurrentHashMap<String, Subscription> store = new ConcurrentHashMap<>();

    public Subscription save(Subscription subscription) {
        store.put(subscription.getId().toString(), subscription);
        return subscription;
    }

    public List<Subscription> findAll() {
        List<Subscription> subscriptions = new ArrayList<>(store.values());
        Collections.sort(subscriptions, (a, b) -> a.getAddedAt().compareTo(b.getAddedAt()));
        return subscriptions;
    }
}
