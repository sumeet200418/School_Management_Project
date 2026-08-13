package com.School.SchoolManagement.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.School.SchoolManagement.dto.ExamResultRequest;
import com.School.SchoolManagement.dto.ExamResultResponse;

public interface ExamResultService {

    ExamResultResponse addResult(ExamResultRequest request);

    List<ExamResultResponse> getAllResults();

    ExamResultResponse getResultById(Long id);

    List<ExamResultResponse> getResultsByStudent(Long studentId);

    List<ExamResultResponse> getResultsByExam(Long examId);

    ExamResultResponse updateResult(Long id, ExamResultRequest request);

    void deleteResult(Long id);

    Page<ExamResultResponse> getResults(int page, int size, String sortBy);
}
