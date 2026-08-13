package com.School.SchoolManagement.dto;//The DTO only contains the fields that the client is allowed to send
import java.time.LocalDate;

import com.School.SchoolManagement.entity.Gender;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class StudentRequest {
//StudentRequest:
//Used while creating or updating a student.
//Contains only the fields the client can send.
	

    @NotBlank(message = "First name is required")
    private String firstName;

    private String lastName;

    @Email(message = "Enter a valid email")
    private String email;

    @NotBlank(message = "Phone number is required")
    private String phone;

    @NotNull(message = "Gender is required")
    private Gender gender;

    @NotNull(message = "Date of Birth is required")
    private LocalDate dateOfBirth;

    @NotBlank(message = "Address is required")
    private String address;

    @NotNull(message = "Class Id is required")
    private Long classId;

    @NotNull(message = "SectionId is required")
    private Long sectionId;

    @NotNull(message = "Admission Date is required")
    private LocalDate admissionDate;
	
	
	

}
