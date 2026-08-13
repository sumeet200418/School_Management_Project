package com.School.SchoolManagement.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.School.SchoolManagement.dto.SubjectResponse;
import com.School.SchoolManagement.dto.TeacherRequest;
import com.School.SchoolManagement.dto.TeacherResponse;
import com.School.SchoolManagement.service.TeacherService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/teachers")
@Validated
public class TeacherController {

    @Autowired
    private TeacherService teacherService;

    // Add Teacher
    @PostMapping
    public ResponseEntity<TeacherResponse> addTeacher(
            @Valid @RequestBody TeacherRequest request) {

        TeacherResponse response = teacherService.addTeacher(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // Get All Teachers
    @GetMapping
    public ResponseEntity<List<TeacherResponse>> getAllTeachers() {

        return ResponseEntity.ok(teacherService.getAllTeachers());
    }

    // Get Teacher By Id
    @GetMapping("/{id}")
    public ResponseEntity<TeacherResponse> getTeacherById(
            @PathVariable Long id) {

        return ResponseEntity.ok(teacherService.getTeacherById(id));
    }

    // Update Teacher
    @PutMapping("/{id}")
    public ResponseEntity<TeacherResponse> updateTeacher(
            @PathVariable Long id,
            @Valid @RequestBody TeacherRequest request) {

        return ResponseEntity.ok(
                teacherService.updateTeacher(id, request));
    }

    // Delete Teacher
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTeacher(
            @PathVariable Long id) {

        teacherService.deleteTeacher(id);

        return ResponseEntity.ok("Teacher deleted successfully.");
    }

    // Pagination
    @GetMapping("/page")
    public ResponseEntity<Page<TeacherResponse>> getTeachers(

            @RequestParam(defaultValue = "0") int page,

            @RequestParam(defaultValue = "5") int size,

            @RequestParam(defaultValue = "firstName") String sortBy) {

        return ResponseEntity.ok(
                teacherService.getTeachers(page, size, sortBy));
    }
    @GetMapping("/search/name/{name}")
    public ResponseEntity<List<TeacherResponse>> searchByName(
            @PathVariable String name) {

        return ResponseEntity.ok(
                teacherService.searchByName(name));
    }
    @GetMapping("/search/email/{email}")
    public ResponseEntity<TeacherResponse> searchByEmail(
            @PathVariable String email) {

        return ResponseEntity.ok(
                teacherService.searchByEmail(email));
    }
    @GetMapping("/search/teacherId/{teacherId}")
    public ResponseEntity<TeacherResponse> searchByTeacherId(
            @PathVariable String teacherId) {

        return ResponseEntity.ok(
                teacherService.searchByTeacherId(teacherId));
    }
    //teacher and Subject mapping
    @PostMapping("/{teacherId}/subjects/{subjectId}")
    public ResponseEntity<TeacherResponse> assignSubject(
            @PathVariable Long teacherId,
            @PathVariable Long subjectId) {

        return ResponseEntity.ok(
                teacherService.assignSubject(teacherId, subjectId));
    }
    @GetMapping("/{teacherId}/subjects")
    public ResponseEntity<List<SubjectResponse>> getTeacherSubjects(
            @PathVariable Long teacherId) {

        return ResponseEntity.ok(
                teacherService.getTeacherSubjects(teacherId));
    }
    @DeleteMapping("/{teacherId}/subjects/{subjectId}")
    public ResponseEntity<String> removeSubject(
            @PathVariable Long teacherId,
            @PathVariable Long subjectId) {

        teacherService.removeSubject(teacherId, subjectId);

        return ResponseEntity.ok("Subject removed successfully");
    }

}
