package com.example.tkmau_service.stats;

import com.example.tkmau_service.dto.TemplateDefinitionDto;
import java.util.List;

public interface TemplateStatsStrategy {

    String metricName();

    Number calculate(List<TemplateDefinitionDto> templates);
}
