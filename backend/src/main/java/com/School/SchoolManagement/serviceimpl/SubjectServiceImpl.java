package com.School.SchoolManagement.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import com.School.SchoolManagement.dto.SubjectRequest;
import com.School.SchoolManagement.dto.SubjectResponse;
import com.School.SchoolManagement.entity.Subject;
import com.School.SchoolManagement.exception.ResorceNotFoundException;
import com.School.SchoolManagement.exception.ResorceNotFoundException;
import com.School.SchoolManagement.repository.SubjectRepository;
import com.School.SchoolManagement.service.SubjectService;

@Service
public class SubjectServiceImpl implements SubjectService {

    @Autowired
    private SubjectRepository subjectRepository;

    @Override
    public SubjectResponse addSubject(SubjectRequest request) {

        if (subjectRepository.existsBySubjectCode(request.getSubjectCode())) {
            throw new RuntimeException("Subject Code already exists");
        }

        Subject subject = new Subject();

        subject.setSubjectCode(request.getSubjectCode());
        subject.setSubjectName(request.getSubjectName());
        subject.setDescription(request.getDescription());
        subject.setCredits(request.getCredits());

        Subject savedSubject = subjectRepository.save(subject);

        return mapToResponse(savedSubject);
    }

    @Override
    public List<SubjectResponse> getAllSubjects() {

        return subjectRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public SubjectResponse getSubjectById(Long id) {

        Subject subject = subjectRepository.findById(id)
                .orElseThrow(() ->
                        new ResorceNotFoundException("Subject not found with id : " + id));

        return mapToResponse(subject);
    }

    @Override
    public SubjectResponse updateSubject(Long id, SubjectRequest request) {

        Subject subject = subjectRepository.findById(id)
                .orElseThrow(() ->
                        new ResorceNotFoundException("Subject not found with id : " + id));

        if (!subject.getSubjectCode().equals(request.getSubjectCode())
                && subjectRepository.existsBySubjectCode(request.getSubjectCode())) {
            throw new RuntimeException("Subject Code already exists");
        }

        subject.setSubjectCode(request.getSubjectCode());
        subject.setSubjectName(request.getSubjectName());
        subject.setDescription(request.getDescription());
        subject.setCredits(request.getCredits());

        Subject updatedSubject = subjectRepository.save(subject);

        return mapToResponse(updatedSubject);
    }

    @Override
    public void deleteSubject(Long id) {

        Subject subject = subjectRepository.findById(id)
                .orElseThrow(() ->
                        new ResorceNotFoundException("Subject not found with id : " + id));

        subjectRepository.delete(subject);
    }

    @Override
    public Page<SubjectResponse> getSubjects(int page, int size, String sortBy) {

        Pageable pageable =
                PageRequest.of(page, size, Sort.by(sortBy).ascending());

        return subjectRepository.findAll(pageable)
                .map(this::mapToResponse);
    }

    private SubjectResponse mapToResponse(Subject subject) {

        SubjectResponse response = new SubjectResponse();

        response.setId(subject.getId());
        response.setSubjectCode(subject.getSubjectCode());
        response.setSubjectName(subject.getSubjectName());
        response.setDescription(subject.getDescription());
        response.setCredits(subject.getCredits());
        response.setStatus(subject.getStatus());
        response.setCreatedAt(subject.getCreatedAt());

        return response;
    }
}
