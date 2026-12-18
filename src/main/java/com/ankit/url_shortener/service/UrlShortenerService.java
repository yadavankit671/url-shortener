package com.ankit.url_shortener.service;

import java.util.*;
import java.security.SecureRandom;

import org.springframework.stereotype.Service;

import com.ankit.url_shortener.model.ShortUrl;
import com.ankit.url_shortener.repository.ShortUrlRepository;

@Service
public class UrlShortenerService {
    
    private final ShortUrlRepository repository;

    private static final String CHARACTERS =
        "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

    private static final int CODE_LENGTH = 8;

    private SecureRandom random = new SecureRandom();

    public UrlShortenerService(ShortUrlRepository repository){
        this.repository = repository;
    }

    public ShortUrl shortenUrl(String originalUrl){

        Optional<ShortUrl> existing = repository.findByOriginalUrl(originalUrl);

        if(repository.existsByOriginalUrl(originalUrl)){
            return existing.get();
        }

        String shortCode;

        do{
            shortCode = ShortCodeGen(originalUrl);
        } while (repository.existsByShortCode(shortCode));
        
        ShortUrl shortUrl = new ShortUrl();
        shortUrl.setOriginalUrl(originalUrl);
        shortUrl.setShortCode(shortCode);
        
        return repository.save(shortUrl);
    }

    private String ShortCodeGen(String originalUrl) {
        StringBuilder shortCode = new StringBuilder(CODE_LENGTH);
        for (int i = 0; i < shortCode.capacity(); i++){
            int index = random.nextInt(CHARACTERS.length());
            shortCode.append(CHARACTERS.charAt(index));
        }
        return shortCode.toString();
    }

    public ShortUrl getOriginalUrl(String shortCode){
        ShortUrl shorturl =  repository.findByShortCode(shortCode).orElse(null
        );
        if(shorturl == null) return null;
        shorturl.updateClickCount();
        repository.save(shorturl);
        return shorturl;
    }

    public List<ShortUrl> getAll(){

        return repository.findAll();
    }
}
