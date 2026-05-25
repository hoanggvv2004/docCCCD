package com.example.tkmau_service.controller;

import com.example.tkmau_service.dto.TemplateDefinitionDto;
import com.example.tkmau_service.service.TemplateSearchService;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/templates")
public class TemplateSearchController {

    private final TemplateSearchService searchService;

    public TemplateSearchController(TemplateSearchService searchService) {
        this.searchService = searchService;
    }

    @GetMapping("/search")
    public List<TemplateDefinitionDto> search(@RequestParam(required = false) String name,
            @RequestParam(required = false) String description,
            @RequestParam(required = false) Integer minFields,
            @RequestParam(required = false) Integer maxFields,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime createdFrom,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime createdTo) {
        return searchService.search(name, description, minFields, maxFields, createdFrom, createdTo);
    }
}
