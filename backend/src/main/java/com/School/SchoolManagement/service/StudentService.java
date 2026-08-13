package com.School.SchoolManagement.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.School.SchoolManagement.dto.StudentRequest;
import com.School.SchoolManagement.dto.StudentResponse;

public interface StudentService {

    // Create Student
    StudentResponse addStudent(StudentRequest request);

    // Get All Students
    List<StudentResponse> getAllStudents();

    // Get Student By Id
    StudentResponse getStudentById(Long id);

    // Update Student
    StudentResponse updateStudent(Long id, StudentRequest request);

    // Delete Student
    void deleteStudent(Long id);

    // Pagination + Sorting
    Page<StudentResponse> getStudents(int page, int size, String sortBy);
    
     //search by name
    List<StudentResponse> searchByName(String name);
    
    //search by email
    StudentResponse searchByEmail(String email);
    
    //search by id
    StudentResponse searchByStudentId(String studentId);

}
