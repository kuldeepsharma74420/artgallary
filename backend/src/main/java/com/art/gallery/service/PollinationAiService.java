package com.art.gallery.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import reactor.core.publisher.Mono;
import java.time.Duration;
import java.util.Map;

@Service
public class PollinationAiService {
    
    private final String apiEndpoint;
    private final WebClient webClient;
    
    public PollinationAiService(@Value("${pollination.ai.endpoint}") String apiEndpoint) {
        this.apiEndpoint = apiEndpoint;
        this.webClient = WebClient.builder()
            .defaultHeader(HttpHeaders.USER_AGENT, "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36")
            .defaultHeader(HttpHeaders.ACCEPT, "image/png,image/jpeg,image/*,*/*")
            .defaultHeader(HttpHeaders.REFERER, "https://pollinations.ai/")
            .build();
    }
    
    public String generateImage(String prompt) {
        // Try multiple Pollination AI endpoints
        String[] endpoints = {
            apiEndpoint + "/" + encodePrompt(prompt) + "?width=1024&height=1024&nologo=true&enhance=true",
            "https://pollinations.ai/p/" + encodePrompt(prompt) + "?width=1024&height=1024",
            "https://image.pollinations.ai/prompt/" + encodePrompt(prompt)
        };
        
        for (String endpoint : endpoints) {
            try {
                System.out.println("Trying Pollinations AI endpoint: " + endpoint);
                
                // Test if endpoint is accessible
                webClient.get()
                    .uri(endpoint)
                    .retrieve()
                    .toBodilessEntity()
                    .timeout(Duration.ofSeconds(15))
                    .block();
                    
                System.out.println("Success! Using endpoint: " + endpoint);
                return endpoint;
            } catch (Exception e) {
                System.out.println("Endpoint failed: " + e.getMessage());
            }
        }
        
        // If all Pollinations endpoints fail, use a reliable free service
        System.out.println("All AI services unavailable, using Picsum fallback...");
        return "https://picsum.photos/1024/1024?random=" + System.currentTimeMillis();
    }
    
    private String encodePrompt(String prompt) {
        try {
            return java.net.URLEncoder.encode(prompt, "UTF-8");
        } catch (Exception e) {
            return prompt.replace(" ", "+");
        }
    }
}