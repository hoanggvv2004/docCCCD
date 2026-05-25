package com.example.tkmau_service.client;

import com.example.tkmau_service.dto.TemplateDefinitionDto;
import java.util.List;

public interface TemplateSourceClient {

    List<TemplateDefinitionDto> fetchTemplates();
}
