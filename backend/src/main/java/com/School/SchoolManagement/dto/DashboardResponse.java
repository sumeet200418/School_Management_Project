package com.School.SchoolManagement.dto;

import lombok.Data;

@Data
public class DashboardResponse {

    private Long totalStudents;

    private Long totalTeachers;

    private Long totalClasses;

    private Long totalSections;

    private Long totalSubjects;

    private Long todayPresent;

    private Long todayAbsent;

    private Long todayLeave;

}
