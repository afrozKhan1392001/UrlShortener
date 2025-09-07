package com.afroz.UrlShortener.service;

import com.afroz.UrlShortener.model.UrlMapping;
import com.afroz.UrlShortener.repository.UrlMappingRepository;
import com.afroz.UrlShortener.util.Base62Encoder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class UrlShorteningService {

    private final UrlMappingRepository repository;
    private final StringRedisTemplate redisTemplate;
    private final AtomicLong counter = new AtomicLong(100000); // Starting ID for Base62

    @Autowired
    public UrlShorteningService(UrlMappingRepository repository, StringRedisTemplate redisTemplate) {
        this.repository = repository;
        this.redisTemplate = redisTemplate;
    }

    public String shortenUrl(String longUrl, String customAlias, LocalDateTime expiry) {
        String shortCode;

        if (customAlias != null && !customAlias.isBlank()) {
            if (repository.existsById(customAlias)) {
                throw new IllegalArgumentException("Custom alias already in use");
            }
            shortCode = customAlias;
        } else {
            shortCode = generateUniqueShortCode();
        }

        UrlMapping mapping = new UrlMapping();
        mapping.setShortCode(shortCode);
        mapping.setLongUrl(longUrl);
        mapping.setCreatedAt(LocalDateTime.now());
        mapping.setExpiry(expiry);

        repository.save(mapping);
        redisTemplate.opsForValue().set(shortCode, longUrl); // Cache for fast lookup

        return shortCode;
    }

    private String generateUniqueShortCode() {
        long id = counter.incrementAndGet();
        return Base62Encoder.encode(id);
    }

    public Optional<UrlMapping> getMapping(String shortCode) {
        return repository.findById(shortCode);
    }
}