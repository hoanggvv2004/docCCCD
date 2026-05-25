package com.example.mau_service.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "image_job")
public class ImageJob {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    private String filename;
    private String status;

    @OneToMany(mappedBy = "job")
    private List<ExtractedField> extractedFields = new ArrayList<>();

    @OneToMany(mappedBy = "job")
    private List<TemplateZone> templateZoneOverrides = new ArrayList<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getFilename() {
        return filename;
    }

    public void setFilename(String filename) {
        this.filename = filename;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<ExtractedField> getExtractedFields() {
        return extractedFields;
    }

    public void setExtractedFields(List<ExtractedField> extractedFields) {
        this.extractedFields = extractedFields;
    }

    public List<TemplateZone> getTemplateZoneOverrides() {
        return templateZoneOverrides;
    }

    public void setTemplateZoneOverrides(List<TemplateZone> templateZoneOverrides) {
        this.templateZoneOverrides = templateZoneOverrides;
    }
}
