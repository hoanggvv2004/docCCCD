package com.example.tkmau_service.dto;

import java.time.LocalDateTime;
import java.util.Map;

public class TemplateTimeStatsResponse {

    private String period;
    private Map<String, Long> buckets;
    private LocalDateTime generatedAt;

    public TemplateTimeStatsResponse(String period, Map<String, Long> buckets, LocalDateTime generatedAt) {
        this.period = period;
        this.buckets = buckets;
        this.generatedAt = generatedAt;
    }

    public String getPeriod() {
        return period;
    }

    public void setPeriod(String period) {
        this.period = period;
    }

    public Map<String, Long> getBuckets() {
        return buckets;
    }

    public void setBuckets(Map<String, Long> buckets) {
        this.buckets = buckets;
    }

    public LocalDateTime getGeneratedAt() {
        return generatedAt;
    }

    public void setGeneratedAt(LocalDateTime generatedAt) {
        this.generatedAt = generatedAt;
    }
}
