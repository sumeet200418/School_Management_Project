package com.School.SchoolManagement.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.School.SchoolManagement.entity.ExamType;

import lombok.Data;

@Data
public class ExamResponse {

    private Long id;

    private String examName;

    private ExamType examType;

    private String academicYear;

    private LocalDate examDate;

    private Boolean status;

    private LocalDateTime createdAt;

}