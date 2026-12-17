package com.ankit.url_shortener.controller;

import java.util.*;

import org.springframework.web.bind.annotation.RestController;

import com.ankit.url_shortener.DTO.ShortUrlRequest;
import com.ankit.url_shortener.model.ShortUrl;
import com.ankit.url_shortener.service.UrlShortenerService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;




@RequestMapping("api/url")
@RestController
public class UrlApiController {
    
    private final UrlShortenerService urlShortenerService;

    @PostMapping
    public ShortUrl createShortUrl(@RequestBody ShortUrlRequest request) {
        
        ShortUrl shorturl = urlShortenerService.shortenUrl(request.getOriginalUrl());
        return shorturl;
    }
    
    @GetMapping("/{shortCode}")
    public ShortUrl getOriginalUrl(@PathVariable String shortCode) {
        return urlShortenerService.getOriginalUrl(shortCode);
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
    
    
    public UrlApiController(UrlShortenerService urlShortenerService){
        this.urlShortenerService = urlShortenerService;
    }
    
}
