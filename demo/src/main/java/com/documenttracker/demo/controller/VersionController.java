package com.documenttracker.demo.controller;

import java.io.File;
import java.io.IOException;

import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.documenttracker.demo.service.VersionService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
@RequestMapping("/versions")
public class VersionController {

    private final VersionService versionService;

    @PostMapping("/upload")
    public String uploadVersion(@RequestParam Long documentId,
                                @RequestParam Long userId,
                                @RequestParam("file") MultipartFile file,
                                @RequestParam(required = false) String changeNotes) throws IOException {
        versionService.uploadNewVersion(documentId, userId, file, changeNotes);
        return "redirect:/documents/" + documentId + "/versions";
    }

    @GetMapping("/{versionId}/download")
    public ResponseEntity<FileSystemResource> downloadVersion(@PathVariable Long versionId) {
        File file = versionService.getVersionFile(versionId);
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + file.getName())
                .body(new FileSystemResource(file));
    }
}
