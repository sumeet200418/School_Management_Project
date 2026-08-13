package com.School.SchoolManagement.dto;

import lombok.Data;

@Data
public class SectionResponse {

    private Long id;

    private String sectionName;

    private Integer capacity;

    private Boolean status;

    private String className;

}