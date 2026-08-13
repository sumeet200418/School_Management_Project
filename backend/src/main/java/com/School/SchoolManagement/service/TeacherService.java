package com.School.SchoolManagement.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.School.SchoolManagement.dto.SubjectResponse;
import com.School.SchoolManagement.dto.TeacherRequest;
import com.School.SchoolManagement.dto.TeacherResponse;

public interface TeacherService {

    TeacherResponse addTeacher(TeacherRequest request);

    List<TeacherResponse> getAllTeachers();

    TeacherResponse getTeacherById(Long id);

    TeacherResponse updateTeacher(Long id, TeacherRequest request);

    void deleteTeacher(Long id);

    Page<TeacherResponse> getTeachers(int page, int size, String sortBy);
    
    List<TeacherResponse> searchByName(String name);

    TeacherResponse searchByEmail(String email);

    TeacherResponse searchByTeacherId(String teacherId);
    
    TeacherResponse assignSubject(Long teacherId, Long subjectId);

    List<SubjectResponse> getTeacherSubjects(Long teacherId);

    void removeSubject(Long teacherId, Long subjectId);

}
