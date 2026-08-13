package com.School.SchoolManagement.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.School.SchoolManagement.entity.Gender;

import lombok.Data;

@Data
public class TeacherResponse {

    private Long id;

    private String teacherId;

    private String firstName;

    private String lastName;

    private String email;

    private String phone;

    private Gender gender;

    private LocalDate dateOfBirth;

    private String qualification;

    private String specialization;

    private Double salary;

    private LocalDate joiningDate;

    private Boolean status;

    private LocalDateTime createdAt;
    
    private String photo;

}
