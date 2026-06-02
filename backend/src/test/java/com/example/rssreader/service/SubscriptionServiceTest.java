package com.example.rssreader.service;

import com.example.rssreader.model.Subscription;
import com.example.rssreader.repository.InMemorySubscriptionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SubscriptionServiceTest {

    private SubscriptionService service;

    @BeforeEach
    void setUp() {
        service = new SubscriptionService(new InMemorySubscriptionRepository());
    }

    @Test
    void addSubscription_shouldCreateSubscriptionWithGivenUrl() {
        Subscription result = service.addSubscription("https://example.com/feed");

        assertNotNull(result.getId());
        assertEquals("https://example.com/feed", result.getUrl());
        assertNotNull(result.getAddedAt());
    }

    @Test
    void addSubscription_shouldThrowExceptionWhenUrlIsBlank() {
        assertThrows(IllegalArgumentException.class, () -> service.addSubscription(""));
        assertThrows(IllegalArgumentException.class, () -> service.addSubscription("   "));
    }

    @Test
    void getAllSubscriptions_shouldReturnEmptyListInitially() {
        List<Subscription> subscriptions = service.getAllSubscriptions();
        assertTrue(subscriptions.isEmpty());
    }

    @Test
    void getAllSubscriptions_shouldReturnAddedSubscriptionsInOrder() {
        service.addSubscription("https://first.com/feed");
        service.addSubscription("https://second.com/feed");

        List<Subscription> subscriptions = service.getAllSubscriptions();
        assertEquals(2, subscriptions.size());
        assertEquals("https://first.com/feed", subscriptions.get(0).getUrl());
        assertEquals("https://second.com/feed", subscriptions.get(1).getUrl());
    }
}
