package com.School.SchoolManagement.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SubjectRequest {

    @NotBlank(message = "Subject Code is required")
    private String subjectCode;

    @NotBlank(message = "Subject Name is required")
    private String subjectName;

    private String description;

    @NotNull(message = "Credits are required")
    @Min(value = 1, message = "Credits must be greater than 0")
    private Integer credits;
}
