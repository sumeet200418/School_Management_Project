package com.School.SchoolManagement.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SectionRequest {

    @NotBlank
    private String sectionName;

    @NotNull
    private Integer capacity;

    @NotNull
    private Long classId;

}
