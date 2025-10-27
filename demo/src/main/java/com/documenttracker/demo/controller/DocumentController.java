package com.documenttracker.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.documenttracker.demo.model.Document;
import com.documenttracker.demo.service.DocumentService;
import com.documenttracker.demo.service.VersionService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
@RequestMapping("/documents")
public class DocumentController {

    private final DocumentService documentService;
    private final VersionService versionService;

    @GetMapping
    public String getDocuments(Model model) {
        model.addAttribute("documents", documentService.getAllDocuments());
        model.addAttribute("document", new Document());
        return "documents";
    }

    @PostMapping
    public String addDocument(@RequestParam Long userId, @ModelAttribute Document doc) {
        documentService.createDocument(userId, doc);
        return "redirect:/documents";
    }

    @GetMapping("/{id}/versions")
    public String getVersions(@PathVariable Long id, Model model) {
        model.addAttribute("versions", versionService.getVersions(id));
        model.addAttribute("documentId", id);
        return "versions";
    }
}
