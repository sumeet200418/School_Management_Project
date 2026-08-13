package com.School.SchoolManagement.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ClassResponse {

    private Long id;

    private String className;

    private String description;

    private Boolean status;

    private LocalDateTime createdAt;
}
