package com.art.gallery.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.http.HttpHeaders;
import org.springframework.core.io.buffer.DataBufferUtils;
import reactor.core.publisher.Flux;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.UUID;
import java.time.Duration;

@Service
public class FileStorageService {
    
    @Value("${file.upload-dir}")
    private String uploadDir;
    
    private final WebClient webClient;
    
    public FileStorageService() {
        this.webClient = WebClient.builder()
            .defaultHeader(HttpHeaders.USER_AGENT, "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36")
            .defaultHeader(HttpHeaders.ACCEPT, "image/png,image/*,*/*")
            .build();
    }
    
    public String downloadAndSaveImage(String imageUrl) throws IOException {
        // Create upload directory if it doesn't exist
        Path uploadPath = Paths.get(uploadDir);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }
        
        // Generate unique filename
        String fileName = UUID.randomUUID().toString() + ".png";
        Path filePath = uploadPath.resolve(fileName);
        
        try {
            // Handle base64 data URLs (from Hugging Face)
            if (imageUrl.startsWith("data:image")) {
                String base64Data = imageUrl.substring(imageUrl.indexOf(",") + 1);
                byte[] imageBytes = java.util.Base64.getDecoder().decode(base64Data);
                Files.write(filePath, imageBytes);
                return fileName;
            }
            
            // Download image using WebClient for regular URLs
            Flux<byte[]> dataBuffer = webClient.get()
                .uri(imageUrl)
                .retrieve()
                .bodyToFlux(byte[].class)
                .timeout(Duration.ofSeconds(30));
            
            // Write to file
            try (OutputStream outputStream = Files.newOutputStream(filePath, StandardOpenOption.CREATE)) {
                dataBuffer.toStream().forEach(bytes -> {
                    try {
                        outputStream.write(bytes);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                });
            }
            
            return fileName;
        } catch (Exception e) {
            throw new IOException("Failed to download image: " + e.getMessage(), e);
        }
    }
}