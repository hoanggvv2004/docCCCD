package com.example.mau_service.controller;

import java.util.ArrayList;
import java.util.List;

public class TemplateDefinitionRequest {

    private String templateName;
    private String description;
    private String imageBase64;
    private String imageFilename;
    private List<TemplateFieldRequest> fields = new ArrayList<>();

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

    public List<TemplateFieldRequest> getFields() {
        return fields;
    }

    public void setFields(List<TemplateFieldRequest> fields) {
        this.fields = fields;
    }
}
