package com.example.mau_service.repository;

import com.example.mau_service.model.TemplateDefinition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TemplateDefinitionRepository extends JpaRepository<TemplateDefinition, Long> {
}
