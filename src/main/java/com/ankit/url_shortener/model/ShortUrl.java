package com.ankit.url_shortener.model;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "short_urls")
public class ShortUrl {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "original_urls", nullable = false)
    private String originalUrl;

    @Column(name = "short_code", unique = true, nullable = false)
    private String shortCode;

    @Column(name = "click_count")
    private Integer clickCount = 0;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public ShortUrl(){

    }

    public ShortUrl(String originalUrl, String shortCode){
        this.originalUrl = originalUrl;
        this.shortCode = shortCode;
    }

    // setters and getters

    public Long getId(){
        return id;
    }

    public void setOriginalUrl(String originalUrl){
        this.originalUrl = originalUrl;
    }

    public String getOriginalUrl(){
        return originalUrl;
    }

    public void setShortCode(String shortCode){
        this.shortCode = shortCode;
    }

    public String getShortCode(){
        return shortCode;
    }

    public int getClickCount(){
        return clickCount;
    }

    public void updateClickCount(){
        this.clickCount++;
    }
}
