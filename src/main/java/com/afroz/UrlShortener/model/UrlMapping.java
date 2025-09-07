package com.afroz.UrlShortener.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "url_mapping")
@Data
public class UrlMapping {

    @Id
    private String shortCode;

    private String longUrl;
    private LocalDateTime createdAt;
    private LocalDateTime expiry;
}