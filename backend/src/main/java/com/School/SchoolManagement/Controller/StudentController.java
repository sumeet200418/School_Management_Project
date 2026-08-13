package com.School.SchoolManagement.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.School.SchoolManagement.dto.StudentRequest;
import com.School.SchoolManagement.dto.StudentResponse;
import com.School.SchoolManagement.service.StudentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/students")
@Validated
public class StudentController {

    @Autowired
    private StudentService studentService;

    // Add Student
    @PostMapping
    public ResponseEntity<StudentResponse> addStudent(
            @Valid @RequestBody StudentRequest request) {

        StudentResponse response = studentService.addStudent(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // Get All Students
    @GetMapping
    public ResponseEntity<List<StudentResponse>> getAllStudents() {

        return ResponseEntity.ok(studentService.getAllStudents());
    }

    // Get Student By Id
    @GetMapping("/{id}")
    public ResponseEntity<StudentResponse> getStudentById(
            @PathVariable Long id) {

        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    // Update Student
    @PutMapping("/{id}")
    public ResponseEntity<StudentResponse> updateStudent(
            @PathVariable Long id,
            @Valid @RequestBody StudentRequest request) {

        return ResponseEntity.ok(studentService.updateStudent(id, request));
    }

    // Delete Student
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id) {

        studentService.deleteStudent(id);

        return ResponseEntity.ok("Student deleted successfully");
    }

    // Pagination + Sorting
    @GetMapping("/page")
    public ResponseEntity<Page<StudentResponse>> getStudents(

            @RequestParam(defaultValue = "0") int page,

            @RequestParam(defaultValue = "5") int size,

            @RequestParam(defaultValue = "firstName") String sortBy) {

        return ResponseEntity.ok(
                studentService.getStudents(page, size, sortBy));
    }

    // Search By Name
    @GetMapping("/search/name/{name}")
    public ResponseEntity<List<StudentResponse>> searchByName(
            @PathVariable String name) {

        return ResponseEntity.ok(studentService.searchByName(name));
    }

    // Search By Email
    @GetMapping("/search/email/{email}")
    public ResponseEntity<StudentResponse> searchByEmail(
            @PathVariable String email) {

        return ResponseEntity.ok(studentService.searchByEmail(email));
    }

    // Search By Student ID
    @GetMapping("/search/studentId/{studentId}")
    public ResponseEntity<StudentResponse> searchByStudentId(
            @PathVariable String studentId) {

        return ResponseEntity.ok(
                studentService.searchByStudentId(studentId));
    }
}
