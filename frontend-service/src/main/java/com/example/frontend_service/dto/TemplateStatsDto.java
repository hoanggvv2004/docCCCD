package com.example.frontend_service.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.time.LocalDateTime;
import java.util.Map;

@JsonIgnoreProperties(ignoreUnknown = true)
public class TemplateStatsDto {

    private int templateCount;
    private Map<String, Number> metrics;
    private LocalDateTime generatedAt;

    public int getTemplateCount() {
        return templateCount;
    }

    public void setTemplateCount(int templateCount) {
        this.templateCount = templateCount;
    }

    public Map<String, Number> getMetrics() {
        return metrics;
    }

    public void setMetrics(Map<String, Number> metrics) {
        this.metrics = metrics;
    }

    public LocalDateTime getGeneratedAt() {
        return generatedAt;
    }

    public void setGeneratedAt(LocalDateTime generatedAt) {
        this.generatedAt = generatedAt;
    }
}
