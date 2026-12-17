package com.ankit.url_shortener.DTO;


public class ShortUrlRequest {
    private String originalUrl;

    public void setOriginalUrl(String originalUrl){
        this.originalUrl = originalUrl;
    }

    public String getOriginalUrl(){
        return originalUrl;
    }
}
