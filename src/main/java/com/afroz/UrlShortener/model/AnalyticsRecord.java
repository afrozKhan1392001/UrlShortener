package com.afroz.UrlShortener.model;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AnalyticsRecord {
    private String shortCode;
    private String ipAddress;
    private LocalDateTime timestamp;
}