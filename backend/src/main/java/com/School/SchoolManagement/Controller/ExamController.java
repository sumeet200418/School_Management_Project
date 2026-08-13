package com.School.SchoolManagement.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.School.SchoolManagement.dto.ExamRequest;
import com.School.SchoolManagement.dto.ExamResponse;
import com.School.SchoolManagement.service.ExamService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/exams")
@Validated
public class ExamController {

    @Autowired
    private ExamService examService;

    @PostMapping
    public ResponseEntity<ExamResponse> addExam(
            @Valid @RequestBody ExamRequest request) {

        return new ResponseEntity<>(
                examService.addExam(request),
                HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ExamResponse>> getAllExams() {

        return ResponseEntity.ok(
                examService.getAllExams());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExamResponse> getExamById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                examService.getExamById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ExamResponse> updateExam(
            @PathVariable Long id,
            @Valid @RequestBody ExamRequest request) {

        return ResponseEntity.ok(
                examService.updateExam(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteExam(
            @PathVariable Long id) {

        examService.deleteExam(id);

        return ResponseEntity.ok("Exam deleted successfully");
    }

    @GetMapping("/page")
    public ResponseEntity<Page<ExamResponse>> getExams(

            @RequestParam(defaultValue = "0") int page,

            @RequestParam(defaultValue = "5") int size,

            @RequestParam(defaultValue = "examDate") String sortBy) {

        return ResponseEntity.ok(
                examService.getExams(page, size, sortBy));
    }

}
