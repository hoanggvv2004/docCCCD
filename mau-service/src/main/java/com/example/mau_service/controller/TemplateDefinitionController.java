package com.example.mau_service.controller;

import com.example.mau_service.model.TemplateDefinition;
import com.example.mau_service.service.TemplateDefinitionService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/templates")
public class TemplateDefinitionController {

    private final TemplateDefinitionService service;

    public TemplateDefinitionController(TemplateDefinitionService service) {
        this.service = service;
    }

    @GetMapping
    public List<TemplateDefinition> list() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<TemplateDefinition> detail(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<TemplateDefinition> create(@RequestBody TemplateDefinitionRequest request) {
        TemplateDefinition created = service.save(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<TemplateDefinition> update(@PathVariable Long id,
            @RequestBody TemplateDefinitionRequest request) {
        TemplateDefinition updated = service.update(id, request);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
