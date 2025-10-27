package com.documenttracker.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.documenttracker.demo.model.DocumentVersion;

public interface DocumentVersionRepository extends JpaRepository<DocumentVersion, Long> {
    List<DocumentVersion> findByDocument_DocumentIdOrderByVersionNumberDesc(Long documentId);
}
