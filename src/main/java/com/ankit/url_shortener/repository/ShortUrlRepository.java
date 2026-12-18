package com.ankit.url_shortener.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ankit.url_shortener.model.ShortUrl;

public interface ShortUrlRepository extends JpaRepository<ShortUrl, Long>{
    
    Optional<ShortUrl> findByShortCode(String shortCode);
    Optional<ShortUrl> findByOriginalUrl(String originalUrl);

    boolean existsByShortCode(String shortCode);
    boolean existsByOriginalUrl(String OriginalUrl);
}
