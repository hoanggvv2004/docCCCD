package com.example.tkmau_service.stats;

import com.example.tkmau_service.dto.TemplateDefinitionDto;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class TotalFieldCountStrategy implements TemplateStatsStrategy {

    @Override
    public String metricName() {
        return "totalFieldCount";
    }

    @Override
    public Number calculate(List<TemplateDefinitionDto> templates) {
        return templates.stream()
                .mapToInt(template -> template.getFields() != null ? template.getFields().size() : 0)
                .sum();
    }
}
