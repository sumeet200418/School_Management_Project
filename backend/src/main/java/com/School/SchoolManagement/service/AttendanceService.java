package com.School.SchoolManagement.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;

import com.School.SchoolManagement.dto.AttendanceRequest;
import com.School.SchoolManagement.dto.AttendanceResponse;

public interface AttendanceService {

    AttendanceResponse markAttendance(AttendanceRequest request);

    List<AttendanceResponse> getAllAttendance();

    AttendanceResponse getAttendanceById(Long id);

    List<AttendanceResponse> getAttendanceByStudent(Long studentId);

    List<AttendanceResponse> getAttendanceByDate(LocalDate attendanceDate);

    AttendanceResponse updateAttendance(Long id, AttendanceRequest request);

    void deleteAttendance(Long id);

    Page<AttendanceResponse> getAttendance(int page, int size, String sortBy);

}
