package com.example.rssreader.controller;

import com.example.rssreader.model.Subscription;
import com.example.rssreader.service.SubscriptionService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(SubscriptionController.class)
class SubscriptionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private SubscriptionService subscriptionService;

    @Test
    void addSubscription_shouldReturn400WhenUrlIsEmpty() throws Exception {
        when(subscriptionService.addSubscription("")).thenThrow(new IllegalArgumentException("url must not be empty"));

        mockMvc.perform(post("/api/subscriptions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"url\":\"\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("url must not be empty"));
    }

    @Test
    void addSubscription_shouldReturn201AndSubscription() throws Exception {
        Subscription expected = new Subscription("https://example.com/feed");
        when(subscriptionService.addSubscription("https://example.com/feed")).thenReturn(expected);

        mockMvc.perform(post("/api/subscriptions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"url\":\"https://example.com/feed\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.url").value("https://example.com/feed"))
                .andExpect(jsonPath("$.id").isNotEmpty());
    }

    @Test
    void listSubscriptions_shouldReturn200AndList() throws Exception {
        Subscription sub = new Subscription("https://example.com/feed");
        when(subscriptionService.getAllSubscriptions()).thenReturn(List.of(sub));

        mockMvc.perform(get("/api/subscriptions"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].url").value("https://example.com/feed"));
    }

    @Test
    void listSubscriptions_shouldReturnEmptyArrayWhenNone() throws Exception {
        when(subscriptionService.getAllSubscriptions()).thenReturn(List.of());

        mockMvc.perform(get("/api/subscriptions"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(0));
    }
}
