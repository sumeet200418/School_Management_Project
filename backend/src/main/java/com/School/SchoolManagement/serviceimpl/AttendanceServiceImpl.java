package com.School.SchoolManagement.serviceimpl;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.School.SchoolManagement.dto.AttendanceRequest;
import com.School.SchoolManagement.dto.AttendanceResponse;
import com.School.SchoolManagement.entity.Attendance;
import com.School.SchoolManagement.entity.Student;
import com.School.SchoolManagement.exception.ResorceNotFoundException;
import com.School.SchoolManagement.repository.AttendanceRepository;
import com.School.SchoolManagement.repository.StudentRepository;
import com.School.SchoolManagement.service.AttendanceService;

@Service
public class AttendanceServiceImpl implements AttendanceService {

    @Autowired
    private AttendanceRepository attendanceRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public AttendanceResponse markAttendance(AttendanceRequest request) {

        Student student = studentRepository.findById(request.getStudentId())
                .orElseThrow(() ->
                        new ResorceNotFoundException(
                                "Student not found with id : " + request.getStudentId()));

        attendanceRepository
                .findByStudentIdAndAttendanceDate(
                        request.getStudentId(),
                        request.getAttendanceDate())
                .ifPresent(attendance -> {
                    throw new RuntimeException(
                            "Attendance already marked for this student on "
                                    + request.getAttendanceDate());
                });

        Attendance attendance = new Attendance();

        attendance.setStudent(student);
        attendance.setAttendanceDate(request.getAttendanceDate());
        attendance.setStatus(request.getStatus());
        attendance.setRemarks(request.getRemarks());

        Attendance savedAttendance = attendanceRepository.save(attendance);

        return mapToResponse(savedAttendance);
    }

    @Override
    public List<AttendanceResponse> getAllAttendance() {

        return attendanceRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public AttendanceResponse getAttendanceById(Long id) {

        Attendance attendance = attendanceRepository.findById(id)
                .orElseThrow(() ->
                        new ResorceNotFoundException(
                                "Attendance not found with id : " + id));

        return mapToResponse(attendance);
    }

    @Override
    public List<AttendanceResponse> getAttendanceByStudent(Long studentId) {

        studentRepository.findById(studentId)
                .orElseThrow(() ->
                        new ResorceNotFoundException(
                                "Student not found with id : " + studentId));

        return attendanceRepository.findByStudentId(studentId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<AttendanceResponse> getAttendanceByDate(LocalDate attendanceDate) {

        return attendanceRepository.findByAttendanceDate(attendanceDate)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public AttendanceResponse updateAttendance(Long id, AttendanceRequest request) {

        Attendance attendance = attendanceRepository.findById(id)
                .orElseThrow(() ->
                        new ResorceNotFoundException(
                                "Attendance not found with id : " + id));

        Student student = studentRepository.findById(request.getStudentId())
                .orElseThrow(() ->
                        new ResorceNotFoundException(
                                "Student not found with id : " + request.getStudentId()));

        attendance.setStudent(student);
        attendance.setAttendanceDate(request.getAttendanceDate());
        attendance.setStatus(request.getStatus());
        attendance.setRemarks(request.getRemarks());

        Attendance updatedAttendance = attendanceRepository.save(attendance);

        return mapToResponse(updatedAttendance);
    }

    @Override
    public void deleteAttendance(Long id) {

        Attendance attendance = attendanceRepository.findById(id)
                .orElseThrow(() ->
                        new ResorceNotFoundException(
                                "Attendance not found with id : " + id));

        attendanceRepository.delete(attendance);
    }

    @Override
    public Page<AttendanceResponse> getAttendance(int page, int size, String sortBy) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(sortBy).ascending());

        return attendanceRepository.findAll(pageable)
                .map(this::mapToResponse);
    }

    // ==========================
    // Common Mapper Method
    // ==========================

    private AttendanceResponse mapToResponse(Attendance attendance) {

        AttendanceResponse response = new AttendanceResponse();

        response.setId(attendance.getId());

        response.setStudentId(attendance.getStudent().getStudentId());

        response.setStudentName(
                attendance.getStudent().getFirstName()
                        + " "
                        + attendance.getStudent().getLastName());

        response.setAttendanceDate(attendance.getAttendanceDate());

        response.setStatus(attendance.getStatus());

        response.setRemarks(attendance.getRemarks());

        return response;
    }
}
