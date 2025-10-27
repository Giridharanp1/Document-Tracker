package com.documenttracker.demo.service;

import com.documenttracker.demo.model.*;
import com.documenttracker.demo.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.*;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VersionService {

    private final DocumentVersionRepository versionRepository;
    private final DocumentRepository documentRepository;
    private final UserRepository userRepository;

    @Value("${file.upload-dir}")
    private String uploadDir;

    public DocumentVersion uploadNewVersion(Long documentId, Long userId, MultipartFile file, String changeNotes) throws IOException {
        Document document = documentRepository.findById(documentId).orElseThrow();
        User uploader = userRepository.findById(userId).orElseThrow();

        // Create directory if not exists
        Files.createDirectories(Paths.get(uploadDir));

        // Increment version number
        int nextVersion = document.getLatestVersion() + 1;

        String filename = "doc_" + documentId + "_v" + nextVersion + "_" + file.getOriginalFilename();
        Path filePath = Paths.get(uploadDir, filename);
        file.transferTo(filePath.toFile());

        DocumentVersion version = DocumentVersion.builder()
                .document(document)
                .uploadedBy(uploader)
                .versionNumber(nextVersion)
                .filePath(filePath.toString())
                .changeNotes(changeNotes)
                .build();

        versionRepository.save(version);
        document.setLatestVersion(nextVersion);
        documentRepository.save(document);
        return version;
    }

    public List<DocumentVersion> getVersions(Long documentId) {
        return versionRepository.findByDocument_DocumentIdOrderByVersionNumberDesc(documentId);
    }

    public File getVersionFile(Long versionId) {
        DocumentVersion version = versionRepository.findById(versionId).orElseThrow();
        return new File(version.getFilePath());
    }
}
