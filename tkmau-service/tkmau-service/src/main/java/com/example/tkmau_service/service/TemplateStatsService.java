package com.example.tkmau_service.service;

import com.example.tkmau_service.client.TemplateSourceClient;
import com.example.tkmau_service.dto.TemplateDefinitionDto;
import com.example.tkmau_service.dto.TemplateStatsResponse;
import com.example.tkmau_service.stats.TemplateStatsStrategy;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class TemplateStatsService {

    private static final Logger logger = LoggerFactory.getLogger(TemplateStatsService.class);

    private final TemplateSourceClient sourceClient;
    private final List<TemplateStatsStrategy> strategies;

    public TemplateStatsService(TemplateSourceClient sourceClient, List<TemplateStatsStrategy> strategies) {
        this.sourceClient = sourceClient;
        this.strategies = strategies;
    }

    public TemplateStatsResponse getStats() {
        try {
            logger.info("Fetching templates from source client...");
            List<TemplateDefinitionDto> templates = sourceClient.fetchTemplates();
            
            if (templates == null) {
                logger.warn("Received null templates from source client");
                templates = List.of();
            }
            
            logger.info("Retrieved {} templates from source", templates.size());
            
            Map<String, Number> metrics = new LinkedHashMap<>();
            for (TemplateStatsStrategy strategy : strategies) {
                try {
                    Number value = strategy.calculate(templates);
                    metrics.put(strategy.metricName(), value);
                    logger.debug("Calculated {}: {}", strategy.metricName(), value);
                } catch (Exception e) {
                    logger.error("Error calculating metric {}: {}", strategy.metricName(), e.getMessage(), e);
                    throw e;
                }
            }
            
            int templateCount = metrics.getOrDefault("templateCount", templates.size()).intValue();
            logger.info("Stats computed successfully: {} templates", templateCount);
            return new TemplateStatsResponse(templateCount, metrics, LocalDateTime.now());
        } catch (Exception e) {
            logger.error("Error in getStats: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to calculate stats: " + e.getMessage(), e);
        }
    }
}
