package com.example.frontend_service.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.time.LocalDateTime;
import java.util.Map;

@JsonIgnoreProperties(ignoreUnknown = true)
public class TemplateTimeStatsDto {

    private String period;
    private Map<String, Long> buckets;
    private LocalDateTime generatedAt;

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
