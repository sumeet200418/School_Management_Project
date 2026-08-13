package com.School.SchoolManagement.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.School.SchoolManagement.dto.SubjectRequest;
import com.School.SchoolManagement.dto.SubjectResponse;

public interface SubjectService {

    SubjectResponse addSubject(SubjectRequest request);

    List<SubjectResponse> getAllSubjects();

    SubjectResponse getSubjectById(Long id);

    SubjectResponse updateSubject(Long id, SubjectRequest request);

    void deleteSubject(Long id);

    Page<SubjectResponse> getSubjects(int page, int size, String sortBy);
}
