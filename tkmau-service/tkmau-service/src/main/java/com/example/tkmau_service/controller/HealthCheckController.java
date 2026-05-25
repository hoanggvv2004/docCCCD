package com.example.tkmau_service.controller;

import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

@RestController
@RequestMapping("/api/health")
public class HealthCheckController {

    private static final Logger logger = LoggerFactory.getLogger(HealthCheckController.class);

    private final RestClient.Builder restClientBuilder;
    private final String sourceBaseUrl;

    public HealthCheckController(RestClient.Builder restClientBuilder,
            @Value("${template.source.base-url:http://localhost:8081}") String sourceBaseUrl) {
        this.restClientBuilder = restClientBuilder;
        this.sourceBaseUrl = sourceBaseUrl;
    }

    @GetMapping
    public ResponseEntity<Map<String, Object>> health() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "UP");
        response.put("service", "tkmau-service");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/mau-service")
    public ResponseEntity<Map<String, String>> checkMauService() {
        Map<String, String> response = new HashMap<>();
        try {
            logger.info("Checking mau-service at {}", sourceBaseUrl);
            RestClient client = restClientBuilder.baseUrl(sourceBaseUrl).build();
            String result = client.get()
                    .uri("/api/templates")
                    .retrieve()
                    .body(String.class);
            
            response.put("mau_service_status", "OK");
            response.put("mau_service_url", sourceBaseUrl);
            response.put("response_preview", result != null && result.length() > 100 
                ? result.substring(0, 100) + "..." 
                : result);
            logger.info("mau-service check successful");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            logger.error("Failed to check mau-service: {}", e.getMessage(), e);
            response.put("mau_service_status", "ERROR");
            response.put("mau_service_url", sourceBaseUrl);
            response.put("error", e.getMessage());
            response.put("error_type", e.getClass().getSimpleName());
            return ResponseEntity.status(503).body(response);
        }
    }
}
