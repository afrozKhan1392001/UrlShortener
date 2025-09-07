package com.afroz.UrlShortener.service;

import com.afroz.UrlShortener.model.UrlMapping;
import com.afroz.UrlShortener.repository.UrlMappingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class RedirectService {

    private final UrlMappingRepository repository;
    private final StringRedisTemplate redisTemplate;

    @Autowired
    public RedirectService(UrlMappingRepository repository, StringRedisTemplate redisTemplate) {
        this.repository = repository;
        this.redisTemplate = redisTemplate;
    }

    public Optional<String> resolveUrl(String shortCode) {
        String cachedUrl = redisTemplate.opsForValue().get(shortCode);
        if (cachedUrl != null) return Optional.of(cachedUrl);

        Optional<UrlMapping> mappingOpt = repository.findById(shortCode);
        if (mappingOpt.isPresent()) {
            UrlMapping mapping = mappingOpt.get();
            if (mapping.getExpiry() != null && mapping.getExpiry().isBefore(LocalDateTime.now())) {
                return Optional.empty(); // expired
            }
            redisTemplate.opsForValue().set(shortCode, mapping.getLongUrl());
            return Optional.of(mapping.getLongUrl());
        }
        return Optional.empty(); // not found
    }
}