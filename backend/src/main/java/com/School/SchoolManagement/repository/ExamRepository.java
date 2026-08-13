package com.School.SchoolManagement.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.School.SchoolManagement.entity.Exam;

public interface ExamRepository extends JpaRepository<Exam, Long> {

    List<Exam> findByExamNameContainingIgnoreCase(String examName);

}
