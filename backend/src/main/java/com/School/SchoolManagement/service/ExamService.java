package com.School.SchoolManagement.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.School.SchoolManagement.dto.ExamRequest;
import com.School.SchoolManagement.dto.ExamResponse;

public interface ExamService {

    ExamResponse addExam(ExamRequest request);

    List<ExamResponse> getAllExams();

    ExamResponse getExamById(Long id);

    ExamResponse updateExam(Long id, ExamRequest request);

    void deleteExam(Long id);

    Page<ExamResponse> getExams(int page, int size, String sortBy);

}
