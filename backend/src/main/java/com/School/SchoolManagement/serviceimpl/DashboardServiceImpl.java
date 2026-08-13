package com.School.SchoolManagement.serviceimpl;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.School.SchoolManagement.dto.DashboardResponse;
import com.School.SchoolManagement.entity.AttendanceStatus;
import com.School.SchoolManagement.repository.AttendanceRepository;
import com.School.SchoolManagement.repository.SchoolClassRepository;
import com.School.SchoolManagement.repository.SectionRepository;
import com.School.SchoolManagement.repository.StudentRepository;
import com.School.SchoolManagement.repository.SubjectRepository;
import com.School.SchoolManagement.repository.TeacherRepository;
import com.School.SchoolManagement.service.DashboardService;

@Service
public class DashboardServiceImpl implements DashboardService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private TeacherRepository teacherRepository;

    @Autowired
    private SchoolClassRepository schoolClassRepository;

    @Autowired
    private SectionRepository sectionRepository;

    @Autowired
    private SubjectRepository subjectRepository;

    @Autowired
    private AttendanceRepository attendanceRepository;
    
    @Override
    public DashboardResponse getDashboard() {

        DashboardResponse response = new DashboardResponse();

        response.setTotalStudents(studentRepository.count());

        response.setTotalTeachers(teacherRepository.count());

        response.setTotalClasses(schoolClassRepository.count());

        response.setTotalSections(sectionRepository.count());

        response.setTotalSubjects(subjectRepository.count());

        LocalDate today = LocalDate.now();

        response.setTodayPresent(
                attendanceRepository.countByAttendanceDateAndStatus(
                        today,
                        AttendanceStatus.PRESENT));

        response.setTodayAbsent(
                attendanceRepository.countByAttendanceDateAndStatus(
                        today,
                        AttendanceStatus.ABSENT));

        response.setTodayLeave(
                attendanceRepository.countByAttendanceDateAndStatus(
                        today,
                        AttendanceStatus.LEAVE));

        return response;
    }

}
