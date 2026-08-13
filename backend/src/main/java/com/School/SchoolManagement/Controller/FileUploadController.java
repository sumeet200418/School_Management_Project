package com.School.SchoolManagement.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.School.SchoolManagement.service.FileUploadService;

@RestController
@RequestMapping("/api/upload")
public class FileUploadController {

    @Autowired
    private FileUploadService fileUploadService;

    @PostMapping("/student/{id}")
    public ResponseEntity<String> uploadStudentPhoto(
            @PathVariable Long id,
            @RequestParam("file") MultipartFile file) {

        String fileName =
                fileUploadService.uploadStudentPhoto(id, file);

        return ResponseEntity.ok(
                "Student photo uploaded successfully : " + fileName);
    }

    @PostMapping("/teacher/{id}")
    public ResponseEntity<String> uploadTeacherPhoto(
            @PathVariable Long id,
            @RequestParam("file") MultipartFile file) {

        String fileName =
                fileUploadService.uploadTeacherPhoto(id, file);

        return ResponseEntity.ok(
                "Teacher photo uploaded successfully : " + fileName);
    }

}