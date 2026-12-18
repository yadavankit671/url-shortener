package com.ankit.url_shortener.controller;

import java.util.*;

import org.springframework.web.bind.annotation.RestController;

import com.ankit.url_shortener.DTO.ShortUrlRequest;
import com.ankit.url_shortener.model.ShortUrl;
import com.ankit.url_shortener.service.UrlShortenerService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;





@RequestMapping("api/url")
@RestController
public class UrlApiController {
    
    private final UrlShortenerService urlShortenerService;

    @PostMapping
    public ResponseEntity<ShortUrl> createShortUrl(@RequestBody ShortUrlRequest request) {
        
        ShortUrl shorturl = urlShortenerService.shortenUrl(request.getOriginalUrl());
        return ResponseEntity.status(HttpStatus.CREATED).body(shorturl);
    }
    
    @GetMapping("/{shortCode}")
    public ResponseEntity<ShortUrl> getOriginalUrl(@PathVariable String shortCode) {
        ShortUrl response = urlShortenerService.getOriginalUrl(shortCode);
        if(response == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(response);
    }
    @GetMapping("/all-codes")
    public List<String> getAllShortCodes() {
        
        List<String> shortcodes = new ArrayList<>();
        List<ShortUrl> allUrls = urlShortenerService.getAll();

        for (ShortUrl url : allUrls){
            shortcodes.add(url.getShortCode());
        }
        return shortcodes;
    }

    @GetMapping("/error")
    public ResponseEntity<Void> noContent(@RequestParam String param) {
        return ResponseEntity.noContent().build();
    }
    
    
    
    public UrlApiController(UrlShortenerService urlShortenerService){
        this.urlShortenerService = urlShortenerService;
    }
    
}
