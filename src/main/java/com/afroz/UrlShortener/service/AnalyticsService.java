package com.afroz.UrlShortener.service;

import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class AnalyticsService {

    private final ConcurrentHashMap<String, AtomicInteger> clickStats = new ConcurrentHashMap<>();

    public void recordClick(String shortCode) {
        clickStats.computeIfAbsent(shortCode, k -> new AtomicInteger(0)).incrementAndGet();
    }

    public int getClicks(String shortCode) {
        return clickStats.getOrDefault(shortCode, new AtomicInteger(0)).get();
    }
}