package com.School.SchoolManagement.dto;

import java.time.LocalDate;

import com.School.SchoolManagement.entity.AttendanceStatus;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AttendanceRequest {

    @NotNull(message = "Student Id is required")
    private Long studentId;

    @NotNull(message = "Attendance Date is required")
    private LocalDate attendanceDate;

    @NotNull(message = "Attendance Status is required")
    private AttendanceStatus status;

    private String remarks;
}
