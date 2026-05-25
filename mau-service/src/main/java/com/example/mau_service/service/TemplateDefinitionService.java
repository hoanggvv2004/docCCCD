package com.example.mau_service.service;

import com.example.mau_service.controller.TemplateDefinitionRequest;
import com.example.mau_service.controller.TemplateFieldRequest;
import com.example.mau_service.model.TemplateDefinition;
import com.example.mau_service.model.TemplateField;
import com.example.mau_service.repository.TemplateDefinitionRepository;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Base64;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TemplateDefinitionService {

    private final TemplateDefinitionRepository repository;
    private final Path uploadDirectory;

    public TemplateDefinitionService(TemplateDefinitionRepository repository,
            @Value("${upload.base-dir:uploads}") String uploadBaseDir) {
        this.repository = repository;
        this.uploadDirectory = Path.of(uploadBaseDir).toAbsolutePath();
        try {
            Files.createDirectories(this.uploadDirectory);
        } catch (IOException e) {
            throw new IllegalStateException("Failed to create upload directory", e);
        }
    }

    public List<TemplateDefinition> findAll() {
        return repository.findAll();
    }

    public Optional<TemplateDefinition> findById(Long id) {
        return repository.findById(id);
    }

    @Transactional
    public TemplateDefinition save(TemplateDefinitionRequest request) {
        TemplateDefinition templateDefinition = new TemplateDefinition();
        templateDefinition.setTemplateName(request.getTemplateName());
        templateDefinition.setDescription(request.getDescription());

        if (request.getImageBase64() != null && !request.getImageBase64().isBlank()) {
            String filename = request.getImageFilename();
            if (filename == null || filename.isBlank()) {
                filename = "template-image-" + System.currentTimeMillis() + ".png";
            }
            String storedName = filename.replaceAll("[^a-zA-Z0-9.\\-_]", "_");
            Path target = uploadDirectory.resolve(storedName);
            saveBase64Image(request.getImageBase64(), target);
            templateDefinition.setSampleImage("/uploads/" + storedName);
        }

        request.getFields().stream()
                .map(this::toField)
                .forEach(templateDefinition::addField);
        return repository.save(templateDefinition);
    }

    @Transactional
    public TemplateDefinition update(Long id, TemplateDefinitionRequest request) {
        TemplateDefinition templateDefinition = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Template not found: " + id));
        templateDefinition.setTemplateName(request.getTemplateName());
        templateDefinition.setDescription(request.getDescription());
        templateDefinition.getFields().clear();

        if (request.getImageBase64() != null && !request.getImageBase64().isBlank()) {
            String filename = request.getImageFilename();
            if (filename == null || filename.isBlank()) {
                filename = "template-image-" + System.currentTimeMillis() + ".png";
            }
            String storedName = filename.replaceAll("[^a-zA-Z0-9.\\-_]", "_");
            Path target = uploadDirectory.resolve(storedName);
            saveBase64Image(request.getImageBase64(), target);
            templateDefinition.setSampleImage("/uploads/" + storedName);
        }

        request.getFields().stream()
                .map(this::toField)
                .forEach(templateDefinition::addField);
        return repository.save(templateDefinition);
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    private TemplateField toField(TemplateFieldRequest request) {
        TemplateField field = new TemplateField();
        field.setFieldName(request.getFieldName());
        field.setDescription(request.getDescription());
        field.setHeight(request.getHeight());
        field.setWidth(request.getWidth());
        field.setX(request.getX());
        field.setY(request.getY());
        field.setPatternRegex(request.getPatternRegex());
        return field;
    }

    private void saveBase64Image(String base64, Path target) {
        try {
            String cleaned = base64.contains(",") ? base64.substring(base64.indexOf(",") + 1) : base64;
            byte[] data = Base64.getDecoder().decode(cleaned);
            Files.write(target, data, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException e) {
            throw new IllegalStateException("Failed to save image file", e);
        }
    }
}
