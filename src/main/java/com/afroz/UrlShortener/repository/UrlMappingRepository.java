package com.afroz.UrlShortener.repository;

import com.afroz.UrlShortener.model.UrlMapping;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UrlMappingRepository extends JpaRepository<UrlMapping, String> {
}