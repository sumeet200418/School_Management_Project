package com.School.SchoolManagement.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.School.SchoolManagement.dto.ExamResultRequest;
import com.School.SchoolManagement.dto.ExamResultResponse;
import com.School.SchoolManagement.service.ExamResultService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/results")
@Validated
public class ExamResultController {

    @Autowired
    private ExamResultService examResultService;

    // Add Result
    @PostMapping
    public ResponseEntity<ExamResultResponse> addResult(
            @Valid @RequestBody ExamResultRequest request) {

        ExamResultResponse response =
                examResultService.addResult(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // Get All Results
    @GetMapping
    public ResponseEntity<List<ExamResultResponse>> getAllResults() {

        return ResponseEntity.ok(
                examResultService.getAllResults());
    }

    // Get Result By Id
    @GetMapping("/{id}")
    public ResponseEntity<ExamResultResponse> getResultById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                examResultService.getResultById(id));
    }

    // Get Results By Student
    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<ExamResultResponse>> getResultsByStudent(
            @PathVariable Long studentId) {

        return ResponseEntity.ok(
                examResultService.getResultsByStudent(studentId));
    }

    // Get Results By Exam
    @GetMapping("/exam/{examId}")
    public ResponseEntity<List<ExamResultResponse>> getResultsByExam(
            @PathVariable Long examId) {

        return ResponseEntity.ok(
                examResultService.getResultsByExam(examId));
    }

    // Update Result
    @PutMapping("/{id}")
    public ResponseEntity<ExamResultResponse> updateResult(
            @PathVariable Long id,
            @Valid @RequestBody ExamResultRequest request) {

        return ResponseEntity.ok(
                examResultService.updateResult(id, request));
    }

    // Delete Result
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteResult(
            @PathVariable Long id) {

        examResultService.deleteResult(id);

        return ResponseEntity.ok("Result deleted successfully");
    }

    // Pagination
    @GetMapping("/page")
    public ResponseEntity<Page<ExamResultResponse>> getResults(

            @RequestParam(defaultValue = "0") int page,

            @RequestParam(defaultValue = "5") int size,

            @RequestParam(defaultValue = "percentage") String sortBy) {

        return ResponseEntity.ok(
                examResultService.getResults(page, size, sortBy));
    }

}
