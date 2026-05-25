package com.example.tkmau_service.service;

import com.example.tkmau_service.client.TemplateSourceClient;
import com.example.tkmau_service.dto.TemplateDefinitionDto;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class TemplateSearchService {

    private final TemplateSourceClient sourceClient;

    public TemplateSearchService(TemplateSourceClient sourceClient) {
        this.sourceClient = sourceClient;
    }

    public List<TemplateDefinitionDto> search(String name,
            String description,
            Integer minFields,
            Integer maxFields,
            LocalDateTime createdFrom,
            LocalDateTime createdTo) {
        return sourceClient.fetchTemplates().stream()
                .filter(template -> matchesName(template, name))
                .filter(template -> matchesDescription(template, description))
                .filter(template -> matchesFieldCount(template, minFields, maxFields))
                .filter(template -> matchesCreatedFrom(template, createdFrom))
                .filter(template -> matchesCreatedTo(template, createdTo))
                .toList();
    }

    private boolean matchesName(TemplateDefinitionDto template, String name) {
        if (!StringUtils.hasText(name)) {
            return true;
        }
        return template.getTemplateName() != null
                && template.getTemplateName().toLowerCase().contains(name.toLowerCase());
    }

    private boolean matchesDescription(TemplateDefinitionDto template, String description) {
        if (!StringUtils.hasText(description)) {
            return true;
        }
        return template.getDescription() != null
                && template.getDescription().toLowerCase().contains(description.toLowerCase());
    }

    private boolean matchesFieldCount(TemplateDefinitionDto template, Integer minFields, Integer maxFields) {
        int fieldCount = template.getFields() != null ? template.getFields().size() : 0;
        if (minFields != null && fieldCount < minFields) {
            return false;
        }
        if (maxFields != null && fieldCount > maxFields) {
            return false;
        }
        return true;
    }

    private boolean matchesCreatedFrom(TemplateDefinitionDto template, LocalDateTime createdFrom) {
        if (createdFrom == null) {
            return true;
        }
        LocalDateTime createdAt = template.getCreatedAt();
        return createdAt != null && !createdAt.isBefore(createdFrom);
    }

    private boolean matchesCreatedTo(TemplateDefinitionDto template, LocalDateTime createdTo) {
        if (createdTo == null) {
            return true;
        }
        LocalDateTime createdAt = template.getCreatedAt();
        return createdAt != null && !createdAt.isAfter(createdTo);
    }
}
