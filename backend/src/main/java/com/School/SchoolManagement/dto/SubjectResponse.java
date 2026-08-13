package com.School.SchoolManagement.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class SubjectResponse {

    private Long id;

    private String subjectCode;

    private String subjectName;

    private String description;

    private Integer credits;

    private Boolean status;

    private LocalDateTime createdAt;
}
