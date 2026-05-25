package com.example.tkmau_service.stats;

public enum TemplateTimePeriod {
    DAY,
    WEEK,
    MONTH;

    public static TemplateTimePeriod from(String value) {
        if (value == null || value.isBlank()) {
            return DAY;
        }
        return TemplateTimePeriod.valueOf(value.trim().toUpperCase());
    }
}
