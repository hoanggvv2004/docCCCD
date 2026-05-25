package com.example.tkmau_service.dto;

import java.time.LocalDateTime;
import java.util.Map;

public class TemplateStatsResponse {

    private int templateCount;
    private Map<String, Number> metrics;
    private LocalDateTime generatedAt;

    public TemplateStatsResponse(int templateCount, Map<String, Number> metrics, LocalDateTime generatedAt) {
        this.templateCount = templateCount;
        this.metrics = metrics;
        this.generatedAt = generatedAt;
    }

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
