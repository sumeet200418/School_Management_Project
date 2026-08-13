package com.School.SchoolManagement.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.School.SchoolManagement.exception.ResorceNotFoundException;
import com.School.SchoolManagement.repository.StudentRepository;
import com.School.SchoolManagement.repository.TeacherRepository;
import com.School.SchoolManagement.service.FileUploadService;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

import org.springframework.web.multipart.MultipartFile;

import com.School.SchoolManagement.entity.Student;
import com.School.SchoolManagement.entity.Teacher;
import com.School.SchoolManagement.exception.ResorceNotFoundException;

@Service
public class FileUploadServiceImpl implements FileUploadService {

    @Value("${file.upload-dir}")
    private String uploadDir;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private TeacherRepository teacherRepository;
    
    @Override
    public String uploadStudentPhoto(Long studentId, MultipartFile file) {

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() ->
                        new ResorceNotFoundException(
                                "Student not found with id : " + studentId));

        try {

            Path uploadPath = Paths.get(uploadDir);

            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            String fileName = UUID.randomUUID() + "_"
                    + file.getOriginalFilename();

            Path filePath = uploadPath.resolve(fileName);

            Files.copy(file.getInputStream(),
                    filePath,
                    StandardCopyOption.REPLACE_EXISTING);

            student.setPhoto(fileName);

            studentRepository.save(student);

            return fileName;

        } catch (IOException e) {

            throw new RuntimeException("Could not upload file");
        }
    }
    @Override
    public String uploadTeacherPhoto(Long teacherId, MultipartFile file) {

        Teacher teacher = teacherRepository.findById(teacherId)
                .orElseThrow(() ->
                        new ResorceNotFoundException(
                                "Teacher not found with id : " + teacherId));

        try {

            Path uploadPath = Paths.get(uploadDir);

            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            String fileName = UUID.randomUUID() + "_"
                    + file.getOriginalFilename();

            Path filePath = uploadPath.resolve(fileName);

            Files.copy(file.getInputStream(),
                    filePath,
                    StandardCopyOption.REPLACE_EXISTING);

            teacher.setPhoto(fileName);

            teacherRepository.save(teacher);

            return fileName;

        } catch (IOException e) {

            throw new RuntimeException("Could not upload file");
        }
    }

}