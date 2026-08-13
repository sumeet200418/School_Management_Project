package com.School.SchoolManagement.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import com.School.SchoolManagement.dto.SubjectResponse;
import com.School.SchoolManagement.dto.TeacherRequest;
import com.School.SchoolManagement.dto.TeacherResponse;
import com.School.SchoolManagement.entity.Subject;
import com.School.SchoolManagement.entity.Teacher;
import com.School.SchoolManagement.exception.ResorceNotFoundException;
import com.School.SchoolManagement.repository.SubjectRepository;
import com.School.SchoolManagement.repository.TeacherRepository;
import com.School.SchoolManagement.service.TeacherService;

@Service
public class TeacherServiceImpl implements TeacherService {
	
	@Autowired
	private SubjectRepository subjectRepository;

    @Autowired
    private TeacherRepository teacherRepository;

    @Override
    public TeacherResponse addTeacher(TeacherRequest request) {

        if (teacherRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        Teacher teacher = new Teacher();

        teacher.setTeacherId("TEA" + System.currentTimeMillis());
        teacher.setFirstName(request.getFirstName());
        teacher.setLastName(request.getLastName());
        teacher.setEmail(request.getEmail());
        teacher.setPhone(request.getPhone());
        teacher.setGender(request.getGender());
        teacher.setDateOfBirth(request.getDateOfBirth());
        teacher.setQualification(request.getQualification());
        teacher.setSpecialization(request.getSpecialization());
        teacher.setSalary(request.getSalary());
        teacher.setJoiningDate(request.getJoiningDate());

        Teacher savedTeacher = teacherRepository.save(teacher);

        return mapToResponse(savedTeacher);
    }

    @Override
    public List<TeacherResponse> getAllTeachers() {

        return teacherRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public TeacherResponse getTeacherById(Long id) {

        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() ->
                        new ResorceNotFoundException("Teacher not found with id : " + id));

        return mapToResponse(teacher);
    }

    @Override
    public TeacherResponse updateTeacher(Long id, TeacherRequest request) {

        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() ->
                        new ResorceNotFoundException("Teacher not found with id : " + id));

        teacher.setFirstName(request.getFirstName());
        teacher.setLastName(request.getLastName());
        teacher.setEmail(request.getEmail());
        teacher.setPhone(request.getPhone());
        teacher.setGender(request.getGender());
        teacher.setDateOfBirth(request.getDateOfBirth());
        teacher.setQualification(request.getQualification());
        teacher.setSpecialization(request.getSpecialization());
        teacher.setSalary(request.getSalary());
        teacher.setJoiningDate(request.getJoiningDate());

        Teacher updatedTeacher = teacherRepository.save(teacher);

        return mapToResponse(updatedTeacher);
    }

    @Override
    public void deleteTeacher(Long id) {

        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() ->
                        new ResorceNotFoundException("Teacher not found with id : " + id));

        teacherRepository.delete(teacher);
    }

    @Override
    public Page<TeacherResponse> getTeachers(int page, int size, String sortBy) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(sortBy).ascending());

        Page<Teacher> teachers = teacherRepository.findAll(pageable);

        return teachers.map(this::mapToResponse);
    }
    @Override
    public List<TeacherResponse> searchByName(String name) {

        List<Teacher> teachers =
                teacherRepository.findByFirstNameContainingIgnoreCase(name);

        return teachers.stream()
                .map(this::mapToResponse)
                .toList();
    }
    @Override
    public TeacherResponse searchByEmail(String email) {

        Teacher teacher = teacherRepository.findByEmailIgnoreCase(email)
                .orElseThrow(() ->
                        new ResorceNotFoundException("Teacher not found"));

        return mapToResponse(teacher);
    }
    @Override
    public TeacherResponse searchByTeacherId(String teacherId) {

        Teacher teacher = teacherRepository.findByTeacherIdIgnoreCase(teacherId)
                .orElseThrow(() ->
                        new ResorceNotFoundException("Teacher not found"));

        return mapToResponse(teacher);
    }
    @Override
    public TeacherResponse assignSubject(Long teacherId, Long subjectId) {

        Teacher teacher = teacherRepository.findById(teacherId)
                .orElseThrow(() ->
                        new ResorceNotFoundException("Teacher not found"));

        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() ->
                        new ResorceNotFoundException("Subject not found"));

        teacher.getSubjects().add(subject);

        Teacher savedTeacher = teacherRepository.save(teacher);

        return mapToResponse(savedTeacher);
    }
    @Override
    public List<SubjectResponse> getTeacherSubjects(Long teacherId) {

        Teacher teacher = teacherRepository.findById(teacherId)
                .orElseThrow(() ->
                        new ResorceNotFoundException("Teacher not found"));

        return teacher.getSubjects()
                .stream()
                .map(subject -> {

                    SubjectResponse response = new SubjectResponse();

                    response.setId(subject.getId());
                    response.setSubjectCode(subject.getSubjectCode());
                    response.setSubjectName(subject.getSubjectName());
                    response.setDescription(subject.getDescription());
                    response.setCredits(subject.getCredits());
                    response.setStatus(subject.getStatus());
                    response.setCreatedAt(subject.getCreatedAt());

                    return response;

                })
                .toList();
    }
    
    @Override
    public void removeSubject(Long teacherId, Long subjectId) {

        Teacher teacher = teacherRepository.findById(teacherId)
                .orElseThrow(() ->
                        new ResorceNotFoundException("Teacher not found"));

        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() ->
                        new ResorceNotFoundException("Subject not found"));

        teacher.getSubjects().remove(subject);

        teacherRepository.save(teacher);
    }


    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    

    private TeacherResponse mapToResponse(Teacher teacher) {

        TeacherResponse response = new TeacherResponse();

        response.setId(teacher.getId());
        response.setTeacherId(teacher.getTeacherId());
        response.setFirstName(teacher.getFirstName());
        response.setLastName(teacher.getLastName());
        response.setEmail(teacher.getEmail());
        response.setPhone(teacher.getPhone());
        response.setGender(teacher.getGender());
        response.setDateOfBirth(teacher.getDateOfBirth());
        response.setQualification(teacher.getQualification());
        response.setSpecialization(teacher.getSpecialization());
        response.setSalary(teacher.getSalary());
        response.setJoiningDate(teacher.getJoiningDate());
        response.setStatus(teacher.getStatus());
        response.setCreatedAt(teacher.getCreatedAt());
        response.setPhoto(teacher.getPhoto());

        return response;
    }
}
