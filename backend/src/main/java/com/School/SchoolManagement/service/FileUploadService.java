package com.School.SchoolManagement.service;

import org.springframework.web.multipart.MultipartFile;

public interface FileUploadService {

    String uploadStudentPhoto(Long studentId, MultipartFile file);

    String uploadTeacherPhoto(Long teacherId, MultipartFile file);

}
