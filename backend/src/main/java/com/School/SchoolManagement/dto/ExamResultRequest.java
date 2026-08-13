package com.School.SchoolManagement.dto;

import com.School.SchoolManagement.entity.ResultStatus;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ExamResultRequest {

    @NotNull
    private Long studentId;

    @NotNull
    private Long examId;

    @NotNull
    private Double percentage;

    @NotNull
    private String grade;

    @NotNull
    private ResultStatus resultStatus;

    private String remarks;
}
