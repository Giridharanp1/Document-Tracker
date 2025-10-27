package com.documenttracker.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.documenttracker.demo.model.Document;

public interface DocumentRepository extends JpaRepository<Document, Long> {
}
