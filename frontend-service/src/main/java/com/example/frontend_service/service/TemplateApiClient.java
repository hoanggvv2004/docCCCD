package com.example.frontend_service.service;

import com.example.frontend_service.dto.TemplateDefinitionDto;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class TemplateApiClient {

    private final RestTemplate restTemplate;
    private final String backendBaseUrl;

    public TemplateApiClient(@Value("${template.url:http://localhost:8081}") String backendBaseUrl) {
        this.restTemplate = new RestTemplate();
        this.backendBaseUrl = backendBaseUrl;
    }

    public List<TemplateDefinitionDto> findAll() {
        ResponseEntity<TemplateDefinitionDto[]> response = restTemplate.getForEntity(
                backendBaseUrl + "/api/templates", TemplateDefinitionDto[].class);
        if (response.getBody() == null) {
            return Collections.emptyList();
        }
        return Arrays.stream(response.getBody())
                .map(this::normalizeTemplateUrls)
                .toList();
    }

    public TemplateDefinitionDto findById(Long id) {
        TemplateDefinitionDto template = restTemplate.getForObject(backendBaseUrl + "/api/templates/" + id, TemplateDefinitionDto.class);
        return normalizeTemplateUrls(template);
    }

    public TemplateDefinitionDto create(TemplateDefinitionDto dto) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<TemplateDefinitionDto> request = new HttpEntity<>(dto, headers);
        TemplateDefinitionDto created = restTemplate.postForObject(backendBaseUrl + "/api/templates", request, TemplateDefinitionDto.class);
        return normalizeTemplateUrls(created);
    }

    public void update(Long id, TemplateDefinitionDto dto) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<TemplateDefinitionDto> request = new HttpEntity<>(dto, headers);
        restTemplate.exchange(backendBaseUrl + "/api/templates/" + id, HttpMethod.PUT, request, TemplateDefinitionDto.class);
    }

    public void delete(Long id) {
        restTemplate.delete(backendBaseUrl + "/api/templates/" + id);
    }

    private TemplateDefinitionDto normalizeTemplateUrls(TemplateDefinitionDto template) {
        if (template == null) {
            return null;
        }
        String sampleImage = template.getSampleImageUrl();
        if (sampleImage != null && sampleImage.startsWith("/")) {
            template.setSampleImageUrl(backendBaseUrl + sampleImage);
        }
        return template;
    }
}
