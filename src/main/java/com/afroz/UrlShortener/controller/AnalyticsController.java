package com.afroz.UrlShortener.controller;

import com.afroz.UrlShortener.service.AnalyticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/analytics")
public class AnalyticsController {

    @Autowired
    private AnalyticsService analyticsService;

    @GetMapping("/{shortCode}")
    public Map<String, Integer> getStats(@PathVariable String shortCode) {
        int clicks = analyticsService.getClicks(shortCode);
        return Map.of("clicks", clicks);
    }
}