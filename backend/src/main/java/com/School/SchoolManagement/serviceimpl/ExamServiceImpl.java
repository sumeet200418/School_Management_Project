package com.School.SchoolManagement.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import com.School.SchoolManagement.dto.ExamRequest;
import com.School.SchoolManagement.dto.ExamResponse;
import com.School.SchoolManagement.entity.Exam;
import com.School.SchoolManagement.exception.ResorceNotFoundException;
import com.School.SchoolManagement.repository.ExamRepository;
import com.School.SchoolManagement.service.ExamService;

@Service
public class ExamServiceImpl implements ExamService {

    @Autowired
    private ExamRepository examRepository;

    @Override
    public ExamResponse addExam(ExamRequest request) {

        Exam exam = new Exam();

        exam.setExamName(request.getExamName());
        exam.setExamType(request.getExamType());
        exam.setAcademicYear(request.getAcademicYear());
        exam.setExamDate(request.getExamDate());

        Exam savedExam = examRepository.save(exam);

        return mapToResponse(savedExam);
    }

    @Override
    public List<ExamResponse> getAllExams() {

        return examRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public ExamResponse getExamById(Long id) {

        Exam exam = examRepository.findById(id)
                .orElseThrow(() ->
                        new ResorceNotFoundException(
                                "Exam not found with id : " + id));

        return mapToResponse(exam);
    }

    @Override
    public ExamResponse updateExam(Long id, ExamRequest request) {

        Exam exam = examRepository.findById(id)
                .orElseThrow(() ->
                        new ResorceNotFoundException(
                                "Exam not found with id : " + id));

        exam.setExamName(request.getExamName());
        exam.setExamType(request.getExamType());
        exam.setAcademicYear(request.getAcademicYear());
        exam.setExamDate(request.getExamDate());

        Exam updatedExam = examRepository.save(exam);

        return mapToResponse(updatedExam);
    }

    @Override
    public void deleteExam(Long id) {

        Exam exam = examRepository.findById(id)
                .orElseThrow(() ->
                        new ResorceNotFoundException(
                                "Exam not found with id : " + id));

        examRepository.delete(exam);
    }

    @Override
    public Page<ExamResponse> getExams(int page, int size, String sortBy) {

        Pageable pageable =
                PageRequest.of(page, size, Sort.by(sortBy).ascending());

        return examRepository.findAll(pageable)
                .map(this::mapToResponse);
    }

    private ExamResponse mapToResponse(Exam exam) {

        ExamResponse response = new ExamResponse();

        response.setId(exam.getId());
        response.setExamName(exam.getExamName());
        response.setExamType(exam.getExamType());
        response.setAcademicYear(exam.getAcademicYear());
        response.setExamDate(exam.getExamDate());
        response.setStatus(exam.getStatus());
        response.setCreatedAt(exam.getCreatedAt());

        return response;
    }
}
