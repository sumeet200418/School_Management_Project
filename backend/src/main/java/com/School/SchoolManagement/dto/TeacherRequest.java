package com.School.SchoolManagement.dto;

import java.time.LocalDate;

import com.School.SchoolManagement.entity.Gender;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class TeacherRequest {

    @NotBlank
    private String firstName;

    private String lastName;

    @Email
    private String email;

    @NotBlank
    private String phone;

    @NotNull
    private Gender gender;

    @NotNull
    private LocalDate dateOfBirth;

    @NotBlank
    private String qualification;

    @NotBlank
    private String specialization;

    @NotNull
    private Double salary;

    @NotNull
    private LocalDate joiningDate;

}