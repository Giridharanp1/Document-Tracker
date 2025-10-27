package com.documenttracker.demo.service;

import com.documenttracker.demo.model.Document;
import com.documenttracker.demo.model.User;
import com.documenttracker.demo.repository.DocumentRepository;
import com.documenttracker.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DocumentService {
    private final DocumentRepository documentRepository;
    private final UserRepository userRepository;

    public Document createDocument(Long userId, Document doc) {
        User user = userRepository.findById(userId).orElseThrow();
        doc.setUser(user);
        doc.setLatestVersion(1);
        return documentRepository.save(doc);
    }

    public List<Document> getAllDocuments() {
        return documentRepository.findAll();
    }

    public Document getDocument(Long id) {
        return documentRepository.findById(id).orElseThrow();
    }

    public void deleteDocument(Long id) {
        documentRepository.deleteById(id);
    }
}
