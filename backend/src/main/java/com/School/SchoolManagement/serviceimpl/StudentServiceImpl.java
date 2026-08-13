package com.School.SchoolManagement.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.School.SchoolManagement.dto.StudentRequest;
import com.School.SchoolManagement.dto.StudentResponse;
import com.School.SchoolManagement.entity.SchoolClass;
import com.School.SchoolManagement.entity.Section;
import com.School.SchoolManagement.entity.Student;
import com.School.SchoolManagement.exception.ResorceNotFoundException;
import com.School.SchoolManagement.repository.SchoolClassRepository;
import com.School.SchoolManagement.repository.SectionRepository;
import com.School.SchoolManagement.repository.StudentRepository;
import com.School.SchoolManagement.service.StudentService;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

@Service
public class StudentServiceImpl implements StudentService {
	
	
	@Autowired
	private SchoolClassRepository schoolClassRepository;

	@Autowired
	private SectionRepository sectionRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public StudentResponse addStudent(StudentRequest request) {

        // Check duplicate email
        if (studentRepository.existsByEmail(request.getEmail())) {
            throw new ResorceNotFoundException("Email already exists");
        }

        Student student = new Student();

        student.setStudentId("STU" + System.currentTimeMillis());
        student.setFirstName(request.getFirstName());
        student.setLastName(request.getLastName());
        student.setEmail(request.getEmail());
        student.setPhone(request.getPhone());
        student.setGender(request.getGender());
        student.setDateOfBirth(request.getDateOfBirth());
        student.setAddress(request.getAddress());
        SchoolClass schoolClass = schoolClassRepository.findById(request.getClassId())
                .orElseThrow(() ->
                        new ResorceNotFoundException("Class not found with id : "
                                + request.getClassId()));

        Section section = sectionRepository.findById(request.getSectionId())
                .orElseThrow(() ->
                        new ResorceNotFoundException("Section not found with id : "
                                + request.getSectionId()));

        student.setSchoolClass(schoolClass);
        student.setSection(section);
        student.setAdmissionDate(request.getAdmissionDate());

        Student savedStudent = studentRepository.save(student);

        return mapToResponse(savedStudent);
    }

    @Override
    public List<StudentResponse> getAllStudents() {

        List<Student> students = studentRepository.findAll();

        return students.stream()
                .map(this::mapToResponse)
                .toList();
    }
    
    @Override
    public StudentResponse getStudentById(Long id) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() ->
                        new ResorceNotFoundException("Student not found with id : " + id));

        return mapToResponse(student);
    }
    
    @Override
    public StudentResponse updateStudent(Long id, StudentRequest request) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() ->
                        new ResorceNotFoundException("Student not found with id : " + id));

        student.setFirstName(request.getFirstName());
        student.setLastName(request.getLastName());
        student.setEmail(request.getEmail());
        student.setPhone(request.getPhone());
        student.setGender(request.getGender());
        student.setDateOfBirth(request.getDateOfBirth());
        student.setAddress(request.getAddress());
        SchoolClass schoolClass = schoolClassRepository.findById(request.getClassId())
                .orElseThrow(() ->
                        new ResorceNotFoundException("Class not found with id : "
                                + request.getClassId()));

        Section section = sectionRepository.findById(request.getSectionId())
                .orElseThrow(() ->
                        new ResorceNotFoundException("Section not found with id : "
                                + request.getSectionId()));

        student.setSchoolClass(schoolClass);
        student.setSection(section);
        student.setAdmissionDate(request.getAdmissionDate());

        Student updatedStudent = studentRepository.save(student);

        return mapToResponse(updatedStudent);
    }
    
    @Override
    public void deleteStudent(Long id) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() ->
                        new ResorceNotFoundException("Student not found with id : " + id));

        studentRepository.delete(student);
    }
    @Override
    public Page<StudentResponse> getStudents(int page, int size, String sortBy) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(sortBy).ascending()
        );

        Page<Student> students = studentRepository.findAll(pageable);

        return students.map(this::mapToResponse);
    }
    @Override
    public List<StudentResponse> searchByName(String name) {

        List<Student> students =
                studentRepository.findByFirstNameContainingIgnoreCase(name);

        return students.stream()
                .map(this::mapToResponse)
                .toList();
    }
    @Override
    public StudentResponse searchByEmail(String email) {

        Student student = studentRepository.findByEmailIgnoreCase(email)
                .orElseThrow(() ->
                        new ResorceNotFoundException("Student not found"));

        return mapToResponse(student);
    }
    @Override
    public StudentResponse searchByStudentId(String studentId) {

        Student student = studentRepository.findByStudentIdIgnoreCase(studentId)
                .orElseThrow(() ->
                        new ResorceNotFoundException("Student not found"));

        return mapToResponse(student);
    }
    
    

    // Common Mapper Method
    private StudentResponse mapToResponse(Student student) {

        StudentResponse response = new StudentResponse();

        response.setId(student.getId());
        response.setStudentId(student.getStudentId());
        response.setFirstName(student.getFirstName());
        response.setLastName(student.getLastName());
        response.setEmail(student.getEmail());
        response.setPhone(student.getPhone());
        response.setGender(student.getGender());
        response.setDateOfBirth(student.getDateOfBirth());
        response.setAddress(student.getAddress());
        response.setClassName(
                student.getSchoolClass().getClassName());

        response.setSectionName(
                student.getSection().getSectionName());
        response.setAdmissionDate(student.getAdmissionDate());
        response.setStatus(student.getStatus());
        response.setCreatedAt(student.getCreatedAt());
        response.setPhoto(student.getPhoto());

        return response;
    }
}
    	
    	

        
    

