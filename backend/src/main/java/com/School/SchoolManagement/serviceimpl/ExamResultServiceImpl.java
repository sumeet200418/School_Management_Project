package com.School.SchoolManagement.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import com.School.SchoolManagement.dto.ExamResultRequest;
import com.School.SchoolManagement.dto.ExamResultResponse;
import com.School.SchoolManagement.entity.Exam;
import com.School.SchoolManagement.entity.ExamResult;
import com.School.SchoolManagement.entity.Student;
import com.School.SchoolManagement.exception.ResorceNotFoundException;
import com.School.SchoolManagement.repository.ExamRepository;
import com.School.SchoolManagement.repository.ExamResultRepository;
import com.School.SchoolManagement.repository.StudentRepository;
import com.School.SchoolManagement.service.ExamResultService;

@Service
public class ExamResultServiceImpl implements ExamResultService {

    @Autowired
    private ExamResultRepository examResultRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private ExamRepository examRepository;

    @Override
    public ExamResultResponse addResult(ExamResultRequest request) {

        Student student = studentRepository.findById(request.getStudentId())
                .orElseThrow(() -> new ResorceNotFoundException(
                        "Student not found with id : " + request.getStudentId()));

        Exam exam = examRepository.findById(request.getExamId())
                .orElseThrow(() -> new ResorceNotFoundException(
                        "Exam not found with id : " + request.getExamId()));

        ExamResult result = new ExamResult();

        result.setStudent(student);
        result.setExam(exam);
        result.setPercentage(request.getPercentage());
        result.setGrade(request.getGrade());
        result.setResultStatus(request.getResultStatus());
        result.setRemarks(request.getRemarks());

        return mapToResponse(examResultRepository.save(result));
    }

    @Override
    public List<ExamResultResponse> getAllResults() {

        return examResultRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public ExamResultResponse getResultById(Long id) {

        ExamResult result = examResultRepository.findById(id)
                .orElseThrow(() ->
                        new ResorceNotFoundException(
                                "Result not found with id : " + id));

        return mapToResponse(result);
    }

    @Override
    public List<ExamResultResponse> getResultsByStudent(Long studentId) {

        return examResultRepository.findByStudentId(studentId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<ExamResultResponse> getResultsByExam(Long examId) {

        return examResultRepository.findByExamId(examId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public ExamResultResponse updateResult(Long id,
                                           ExamResultRequest request) {

        ExamResult result = examResultRepository.findById(id)
                .orElseThrow(() ->
                        new ResorceNotFoundException(
                                "Result not found with id : " + id));

        Student student = studentRepository.findById(request.getStudentId())
                .orElseThrow(() ->
                        new ResorceNotFoundException(
                                "Student not found"));

        Exam exam = examRepository.findById(request.getExamId())
                .orElseThrow(() ->
                        new ResorceNotFoundException(
                                "Exam not found"));

        result.setStudent(student);
        result.setExam(exam);
        result.setPercentage(request.getPercentage());
        result.setGrade(request.getGrade());
        result.setResultStatus(request.getResultStatus());
        result.setRemarks(request.getRemarks());

        return mapToResponse(examResultRepository.save(result));
    }

    @Override
    public void deleteResult(Long id) {

        ExamResult result = examResultRepository.findById(id)
                .orElseThrow(() ->
                        new ResorceNotFoundException(
                                "Result not found with id : " + id));

        examResultRepository.delete(result);
    }

    @Override
    public Page<ExamResultResponse> getResults(int page,
                                               int size,
                                               String sortBy) {

        Pageable pageable =
                PageRequest.of(page, size, Sort.by(sortBy));

        return examResultRepository.findAll(pageable)
                .map(this::mapToResponse);
    }

    private ExamResultResponse mapToResponse(ExamResult result) {

        ExamResultResponse response = new ExamResultResponse();

        response.setId(result.getId());

        response.setStudentName(
                result.getStudent().getFirstName() + " " +
                result.getStudent().getLastName());

        response.setExamName(result.getExam().getExamName());

        response.setPercentage(result.getPercentage());

        response.setGrade(result.getGrade());

        response.setResultStatus(
                result.getResultStatus().name());

        response.setRemarks(result.getRemarks());

        return response;
    }
}
