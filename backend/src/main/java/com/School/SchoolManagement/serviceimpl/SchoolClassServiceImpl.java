package com.School.SchoolManagement.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import com.School.SchoolManagement.dto.ClassRequest;
import com.School.SchoolManagement.dto.ClassResponse;
import com.School.SchoolManagement.dto.SubjectResponse;
import com.School.SchoolManagement.entity.SchoolClass;
import com.School.SchoolManagement.entity.Subject;
import com.School.SchoolManagement.exception.ResorceNotFoundException;
import com.School.SchoolManagement.repository.SchoolClassRepository;
import com.School.SchoolManagement.repository.SubjectRepository;
import com.School.SchoolManagement.service.SchoolClassService;

@Service
public class SchoolClassServiceImpl implements SchoolClassService {
	
	@Autowired
	private SubjectRepository subjectRepository;

    @Autowired
    private SchoolClassRepository schoolClassRepository;

    @Override
    public ClassResponse addClass(ClassRequest request) {

        if (schoolClassRepository.existsByClassName(request.getClassName())) {
            throw new RuntimeException("Class already exists");
        }

        SchoolClass schoolClass = new SchoolClass();

        schoolClass.setClassName(request.getClassName());
        schoolClass.setDescription(request.getDescription());

        SchoolClass savedClass = schoolClassRepository.save(schoolClass);

        return mapToResponse(savedClass);
    }

    @Override
    public List<ClassResponse> getAllClasses() {

        return schoolClassRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public ClassResponse getClassById(Long id) {

        SchoolClass schoolClass = schoolClassRepository.findById(id)
                .orElseThrow(() ->
                        new ResorceNotFoundException("Class not found with id : " + id));

        return mapToResponse(schoolClass);
    }

    @Override
    public ClassResponse updateClass(Long id, ClassRequest request) {

        SchoolClass schoolClass = schoolClassRepository.findById(id)
                .orElseThrow(() ->
                        new ResorceNotFoundException("Class not found with id : " + id));

        schoolClass.setClassName(request.getClassName());
        schoolClass.setDescription(request.getDescription());

        SchoolClass updatedClass = schoolClassRepository.save(schoolClass);

        return mapToResponse(updatedClass);
    }

    @Override
    public void deleteClass(Long id) {

        SchoolClass schoolClass = schoolClassRepository.findById(id)
                .orElseThrow(() ->
                        new ResorceNotFoundException("Class not found with id : " + id));

        schoolClassRepository.delete(schoolClass);
    }

    @Override
    public Page<ClassResponse> getClasses(int page, int size, String sortBy) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(sortBy).ascending());

        Page<SchoolClass> classes = schoolClassRepository.findAll(pageable);

        return classes.map(this::mapToResponse);
    }
    @Override
    public ClassResponse assignSubject(Long classId, Long subjectId) {

        SchoolClass schoolClass = schoolClassRepository.findById(classId)
                .orElseThrow(() ->
                        new ResorceNotFoundException("Class not found with id : " + classId));

        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() ->
                        new ResorceNotFoundException("Subject not found with id : " + subjectId));

        schoolClass.getSubjects().add(subject);

        SchoolClass updatedClass = schoolClassRepository.save(schoolClass);

        return mapToResponse(updatedClass);
    }
    @Override
    public List<SubjectResponse> getClassSubjects(Long classId) {

        SchoolClass schoolClass = schoolClassRepository.findById(classId)
                .orElseThrow(() ->
                        new ResorceNotFoundException("Class not found with id : " + classId));

        return schoolClass.getSubjects()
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
    public void removeSubject(Long classId, Long subjectId) {

        SchoolClass schoolClass = schoolClassRepository.findById(classId)
                .orElseThrow(() ->
                        new ResorceNotFoundException("Class not found with id : " + classId));

        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() ->
                        new ResorceNotFoundException("Subject not found with id : " + subjectId));

        schoolClass.getSubjects().remove(subject);

        schoolClassRepository.save(schoolClass);
    }
    

    private ClassResponse mapToResponse(SchoolClass schoolClass) {

        ClassResponse response = new ClassResponse();

        response.setId(schoolClass.getId());
        response.setClassName(schoolClass.getClassName());
        response.setDescription(schoolClass.getDescription());
        response.setStatus(schoolClass.getStatus());
        response.setCreatedAt(schoolClass.getCreatedAt());

        return response;
    }
}
