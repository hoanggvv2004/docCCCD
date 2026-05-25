package com.example.frontend_service.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class TemplateDefinitionDto {
    private Long id;
    private String templateName;
    private String description;
    private String imageBase64;
    private String imageFilename;
    private String sampleImageUrl;
    private LocalDateTime createdAt;
    // accept backend JSON field "sampleImage" and keep compatibility
    private String sampleImage;
    private List<TemplateFieldDto> fields = new ArrayList<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTemplateName() {
        return templateName;
    }

    public void setTemplateName(String templateName) {
        this.templateName = templateName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImageBase64() {
        return imageBase64;
    }

    public void setImageBase64(String imageBase64) {
        this.imageBase64 = imageBase64;
    }

    public String getImageFilename() {
        return imageFilename;
    }

    public void setImageFilename(String imageFilename) {
        this.imageFilename = imageFilename;
    }

    public String getSampleImageUrl() {
        if (sampleImageUrl != null && !sampleImageUrl.isBlank()) return sampleImageUrl;
        return sampleImage;
    }

    public void setSampleImageUrl(String sampleImageUrl) {
        this.sampleImageUrl = sampleImageUrl;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    // setter for backend field name
    public void setSampleImage(String sampleImage) {
        this.sampleImage = sampleImage;
    }

    public String getSampleImage() {
        return sampleImage;
    }

    public List<TemplateFieldDto> getFields() {
        return fields;
    }

    public void setFields(List<TemplateFieldDto> fields) {
        this.fields = fields;
    }
}
