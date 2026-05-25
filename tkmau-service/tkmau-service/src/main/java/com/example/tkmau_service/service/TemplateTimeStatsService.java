package com.example.tkmau_service.service;

import com.example.tkmau_service.client.TemplateSourceClient;
import com.example.tkmau_service.dto.TemplateDefinitionDto;
import com.example.tkmau_service.dto.TemplateTimeStatsResponse;
import com.example.tkmau_service.stats.TemplateTimePeriod;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.temporal.WeekFields;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import org.springframework.stereotype.Service;

@Service
public class TemplateTimeStatsService {

    private static final DateTimeFormatter DAY_FORMAT = DateTimeFormatter.ISO_LOCAL_DATE;
    private static final DateTimeFormatter MONTH_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM");

    private final TemplateSourceClient sourceClient;

    public TemplateTimeStatsService(TemplateSourceClient sourceClient) {
        this.sourceClient = sourceClient;
    }

    public TemplateTimeStatsResponse getStats(String periodValue) {
        TemplateTimePeriod period = TemplateTimePeriod.from(periodValue);
        List<TemplateDefinitionDto> templates = sourceClient.fetchTemplates();
        Map<String, Long> buckets = new TreeMap<>();
        for (TemplateDefinitionDto template : templates) {
            if (template.getCreatedAt() == null) {
                continue;
            }
            String key = formatKey(template, period);
            buckets.merge(key, 1L, Long::sum);
        }
        return new TemplateTimeStatsResponse(period.name().toLowerCase(), new LinkedHashMap<>(buckets), java.time.LocalDateTime.now());
    }

    private String formatKey(TemplateDefinitionDto template, TemplateTimePeriod period) {
        return switch (period) {
            case DAY -> template.getCreatedAt().toLocalDate().format(DAY_FORMAT);
            case WEEK -> formatWeek(template.getCreatedAt().toLocalDate());
            case MONTH -> YearMonth.from(template.getCreatedAt()).format(MONTH_FORMAT);
        };
    }

    private String formatWeek(LocalDate date) {
        WeekFields weekFields = WeekFields.ISO;
        int weekBasedYear = date.get(weekFields.weekBasedYear());
        int weekOfYear = date.get(weekFields.weekOfWeekBasedYear());
        return String.format(Locale.ROOT, "%d-W%02d", weekBasedYear, weekOfYear);
    }
}
