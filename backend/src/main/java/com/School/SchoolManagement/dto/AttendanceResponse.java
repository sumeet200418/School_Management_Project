package com.School.SchoolManagement.dto;

import java.time.LocalDate;

import com.School.SchoolManagement.entity.AttendanceStatus;

import lombok.Data;

@Data
public class AttendanceResponse {

    private Long id;

    private String studentId;

    private String studentName;

    private LocalDate attendanceDate;

    private AttendanceStatus status;

    private String remarks;
}
