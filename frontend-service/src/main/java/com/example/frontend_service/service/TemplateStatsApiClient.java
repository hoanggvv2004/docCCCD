package com.example.frontend_service.service;

import com.example.frontend_service.dto.TemplateDefinitionDto;
import com.example.frontend_service.dto.TemplateStatsDto;
import com.example.frontend_service.dto.TemplateTimeStatsDto;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Service
public class TemplateStatsApiClient {

    private final RestTemplate restTemplate;
    private final String statsBaseUrl;

    public TemplateStatsApiClient(@Value("${tkmau.url:http://localhost:8080}") String statsBaseUrl) {
        this.restTemplate = new RestTemplate();
        this.statsBaseUrl = statsBaseUrl;
    }

    public TemplateStatsDto getSummaryStats() {
        return restTemplate.getForObject(statsBaseUrl + "/api/template-stats", TemplateStatsDto.class);
    }

    public TemplateTimeStatsDto getTimeStats(String period) {
        String url = UriComponentsBuilder.fromUriString(statsBaseUrl + "/api/template-stats/time")
                .queryParam("period", period)
                .toUriString();
        return restTemplate.getForObject(url, TemplateTimeStatsDto.class);
    }

    public List<TemplateDefinitionDto> searchTemplates(String name,
            String description,
            Integer minFields,
            Integer maxFields,
            String createdFrom,
            String createdTo) {
        UriComponentsBuilder builder = UriComponentsBuilder.fromUriString(statsBaseUrl + "/api/templates/search");
        if (StringUtils.hasText(name)) {
            builder.queryParam("name", name);
        }
        if (StringUtils.hasText(description)) {
            builder.queryParam("description", description);
        }
        if (minFields != null) {
            builder.queryParam("minFields", minFields);
        }
        if (maxFields != null) {
            builder.queryParam("maxFields", maxFields);
        }
        if (StringUtils.hasText(createdFrom)) {
            builder.queryParam("createdFrom", createdFrom);
        }
        if (StringUtils.hasText(createdTo)) {
            builder.queryParam("createdTo", createdTo);
        }

        TemplateDefinitionDto[] result = restTemplate.getForObject(builder.toUriString(), TemplateDefinitionDto[].class);
        return result != null ? Arrays.asList(result) : Collections.emptyList();
    }
}
