package com.School.SchoolManagement.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.School.SchoolManagement.entity.ExamResult;

public interface ExamResultRepository extends JpaRepository<ExamResult, Long> {

    List<ExamResult> findByStudentId(Long studentId);

    List<ExamResult> findByExamId(Long examId);

}
