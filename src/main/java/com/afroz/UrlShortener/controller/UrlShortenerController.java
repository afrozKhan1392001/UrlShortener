package com.afroz.UrlShortener.controller;

import com.afroz.UrlShortener.service.RedirectService;
import com.afroz.UrlShortener.service.UrlShorteningService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.time.LocalDateTime;
import java.util.Map;

@RestController
public class UrlShortenerController {

    @Autowired
    private UrlShorteningService shorteningService;

    @Autowired
    private RedirectService redirectService;

    @PostMapping("/shorten")
    public ResponseEntity<Map<String, String>> shortenUrl(@RequestBody Map<String, String> body) {
        String longUrl = body.get("longUrl");
        String customAlias = body.get("customAlias");
        LocalDateTime expiry = LocalDateTime.now().plusDays(30); // default expiry

        String shortCode = shorteningService.shortenUrl(longUrl, customAlias, expiry);
        return ResponseEntity.ok(Map.of("shortUrl", "http://localhost:8080/" + shortCode));
    }

    @GetMapping("/{shortCode}")
    public HttpEntity<Object> redirect(@PathVariable String shortCode) {
        return redirectService.resolveUrl(shortCode)
                .map(url -> ResponseEntity.status(301).location(URI.create(url)).build())
                .orElse(ResponseEntity.notFound().build());
    }
}