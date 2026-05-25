package com.example.tkmau_service.stats;

import com.example.tkmau_service.dto.TemplateDefinitionDto;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class TemplateCountStrategy implements TemplateStatsStrategy {

    @Override
    public String metricName() {
        return "templateCount";
    }

    @Override
    public Number calculate(List<TemplateDefinitionDto> templates) {
        return templates.size();
    }
}
