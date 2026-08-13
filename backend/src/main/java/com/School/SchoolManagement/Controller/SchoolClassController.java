package com.School.SchoolManagement.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.School.SchoolManagement.dto.ClassRequest;
import com.School.SchoolManagement.dto.ClassResponse;
import com.School.SchoolManagement.dto.SubjectResponse;
import com.School.SchoolManagement.service.SchoolClassService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/classes")
@Validated
public class SchoolClassController {

    @Autowired
    private SchoolClassService schoolClassService;

    @PostMapping
    public ResponseEntity<ClassResponse> addClass(
            @Valid @RequestBody ClassRequest request) {

        return new ResponseEntity<>(
                schoolClassService.addClass(request),
                HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ClassResponse>> getAllClasses() {

        return ResponseEntity.ok(
                schoolClassService.getAllClasses());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClassResponse> getClassById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                schoolClassService.getClassById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClassResponse> updateClass(
            @PathVariable Long id,
            @Valid @RequestBody ClassRequest request) {

        return ResponseEntity.ok(
                schoolClassService.updateClass(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteClass(
            @PathVariable Long id) {

        schoolClassService.deleteClass(id);

        return ResponseEntity.ok("Class deleted successfully");
    }

    @GetMapping("/page")
    public ResponseEntity<Page<ClassResponse>> getClasses(

            @RequestParam(defaultValue = "0") int page,

            @RequestParam(defaultValue = "5") int size,

            @RequestParam(defaultValue = "className") String sortBy) {

        return ResponseEntity.ok(
                schoolClassService.getClasses(page, size, sortBy));
    }
    @PostMapping("/{classId}/subjects/{subjectId}")
    public ResponseEntity<ClassResponse> assignSubject(
            @PathVariable Long classId,
            @PathVariable Long subjectId) {

        return ResponseEntity.ok(
                schoolClassService.assignSubject(classId, subjectId));
    }
    @GetMapping("/{classId}/subjects")
    public ResponseEntity<List<SubjectResponse>> getClassSubjects(
            @PathVariable Long classId) {

        return ResponseEntity.ok(
                schoolClassService.getClassSubjects(classId));
    }
    @DeleteMapping("/{classId}/subjects/{subjectId}")
    public ResponseEntity<String> removeSubject(
            @PathVariable Long classId,
            @PathVariable Long subjectId) {

        schoolClassService.removeSubject(classId, subjectId);

        return ResponseEntity.ok("Subject removed successfully from class");
    }

}
