package com.example.tkmau_service.client;

import com.example.tkmau_service.dto.TemplateDefinitionDto;
import java.util.Collections;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

@Service
public class MauServiceTemplateSourceClient implements TemplateSourceClient {

    private static final Logger logger = LoggerFactory.getLogger(MauServiceTemplateSourceClient.class);

    private final RestClient restClient;
    private final String sourceBaseUrl;

    public MauServiceTemplateSourceClient(RestClient.Builder restClientBuilder,
            @Value("${template.source.base-url:http://localhost:8081}") String sourceBaseUrl) {
        this.sourceBaseUrl = sourceBaseUrl;
        this.restClient = restClientBuilder.baseUrl(sourceBaseUrl).build();
        logger.info("MauServiceTemplateSourceClient initialized with sourceBaseUrl: {}", sourceBaseUrl);
    }

    @Override
    public List<TemplateDefinitionDto> fetchTemplates() {
        try {
            logger.debug("Fetching templates from {}/api/templates", sourceBaseUrl);
            List<TemplateDefinitionDto> templates = restClient.get()
                    .uri("/api/templates")
                    .retrieve()
                    .body(new ParameterizedTypeReference<List<TemplateDefinitionDto>>() {
                    });
            logger.debug("Successfully fetched {} templates", templates == null ? 0 : templates.size());
            return templates != null ? templates : Collections.emptyList();
        } catch (RestClientException e) {
            logger.error("Failed to fetch templates from {}/api/templates: {}", sourceBaseUrl, e.getMessage(), e);
            throw new RuntimeException("Failed to fetch templates from mau-service: " + e.getMessage(), e);
        } catch (Exception e) {
            logger.error("Unexpected error while fetching templates: {}", e.getMessage(), e);
            throw new RuntimeException("Unexpected error fetching templates: " + e.getMessage(), e);
        }
    }
}
