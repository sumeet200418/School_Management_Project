package com.School.SchoolManagement.dto;

import lombok.Data;

@Data
public class ExamResultResponse {

    private Long id;

    private String studentName;

    private String examName;

    private Double percentage;

    private String grade;

    private String resultStatus;

    private String remarks;
}
