package com.School.SchoolManagement.dto;

import java.time.LocalDate;

import com.School.SchoolManagement.entity.ExamType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ExamRequest {

    @NotBlank(message = "Exam Name is required")
    private String examName;

    @NotNull(message = "Exam Type is required")
    private ExamType examType;

    @NotBlank(message = "Academic Year is required")
    private String academicYear;

    @NotNull(message = "Exam Date is required")
    private LocalDate examDate;

}
