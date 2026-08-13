package com.School.SchoolManagement.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.School.SchoolManagement.dto.ClassRequest;
import com.School.SchoolManagement.dto.ClassResponse;
import com.School.SchoolManagement.dto.SubjectResponse;

public interface SchoolClassService {

    ClassResponse addClass(ClassRequest request);

    List<ClassResponse> getAllClasses();

    ClassResponse getClassById(Long id);

    ClassResponse updateClass(Long id, ClassRequest request);

    void deleteClass(Long id);

    Page<ClassResponse> getClasses(int page, int size, String sortBy);
    
    ClassResponse assignSubject(Long classId, Long subjectId);

    List<SubjectResponse> getClassSubjects(Long classId);

    void removeSubject(Long classId, Long subjectId);
}
