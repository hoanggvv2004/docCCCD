package com.example.tkmau_service.stats;

import com.example.tkmau_service.dto.TemplateDefinitionDto;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class AverageFieldCountStrategy implements TemplateStatsStrategy {

    @Override
    public String metricName() {
        return "averageFieldsPerTemplate";
    }

    @Override
    public Number calculate(List<TemplateDefinitionDto> templates) {
        if (templates.isEmpty()) {
            return 0.0;
        }
        int totalFieldCount = templates.stream()
                .mapToInt(template -> template.getFields() != null ? template.getFields().size() : 0)
                .sum();
        return (double) totalFieldCount / templates.size();
    }
}
