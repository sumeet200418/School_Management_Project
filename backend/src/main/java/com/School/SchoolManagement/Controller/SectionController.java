package com.School.SchoolManagement.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.School.SchoolManagement.dto.SectionRequest;
import com.School.SchoolManagement.dto.SectionResponse;
import com.School.SchoolManagement.service.SectionService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/sections")
@Validated
public class SectionController {

    @Autowired
    private SectionService sectionService;

    @PostMapping
    public ResponseEntity<SectionResponse> addSection(
            @Valid @RequestBody SectionRequest request) {

        return new ResponseEntity<>(
                sectionService.addSection(request),
                HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<SectionResponse>> getAllSections() {

        return ResponseEntity.ok(sectionService.getAllSections());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SectionResponse> getSectionById(
            @PathVariable Long id) {

        return ResponseEntity.ok(sectionService.getSectionById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SectionResponse> updateSection(
            @PathVariable Long id,
            @Valid @RequestBody SectionRequest request) {

        return ResponseEntity.ok(sectionService.updateSection(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteSection(
            @PathVariable Long id) {

        sectionService.deleteSection(id);

        return ResponseEntity.ok("Section deleted successfully");
    }

    @GetMapping("/page")
    public ResponseEntity<Page<SectionResponse>> getSections(

            @RequestParam(defaultValue = "0") int page,

            @RequestParam(defaultValue = "5") int size,

            @RequestParam(defaultValue = "sectionName") String sortBy) {

        return ResponseEntity.ok(
                sectionService.getSections(page, size, sortBy));
    }
}
