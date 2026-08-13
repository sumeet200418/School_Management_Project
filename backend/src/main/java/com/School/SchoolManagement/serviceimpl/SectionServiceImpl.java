package com.School.SchoolManagement.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import com.School.SchoolManagement.dto.SectionRequest;
import com.School.SchoolManagement.dto.SectionResponse;
import com.School.SchoolManagement.entity.SchoolClass;
import com.School.SchoolManagement.entity.Section;
import com.School.SchoolManagement.exception.ResorceNotFoundException;
import com.School.SchoolManagement.exception.ResorceNotFoundException;
import com.School.SchoolManagement.repository.SchoolClassRepository;
import com.School.SchoolManagement.repository.SectionRepository;
import com.School.SchoolManagement.service.SectionService;

@Service
public class SectionServiceImpl implements SectionService {

    @Autowired
    private SectionRepository sectionRepository;

    @Autowired
    private SchoolClassRepository schoolClassRepository;

    @Override
    public SectionResponse addSection(SectionRequest request) {

        SchoolClass schoolClass = schoolClassRepository.findById(request.getClassId())
                .orElseThrow(() ->
                        new ResorceNotFoundException("Class not found with id : " + request.getClassId()));

        Section section = new Section();

        section.setSectionName(request.getSectionName());
        section.setCapacity(request.getCapacity());
        section.setSchoolClass(schoolClass);

        Section savedSection = sectionRepository.save(section);

        return mapToResponse(savedSection);
    }

    @Override
    public List<SectionResponse> getAllSections() {

        return sectionRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public SectionResponse getSectionById(Long id) {

        Section section = sectionRepository.findById(id)
                .orElseThrow(() ->
                        new ResorceNotFoundException("Section not found with id : " + id));

        return mapToResponse(section);
    }

    @Override
    public SectionResponse updateSection(Long id, SectionRequest request) {

        Section section = sectionRepository.findById(id)
                .orElseThrow(() ->
                        new ResorceNotFoundException("Section not found with id : " + id));

        SchoolClass schoolClass = schoolClassRepository.findById(request.getClassId())
                .orElseThrow(() ->
                        new ResorceNotFoundException("Class not found with id : " + request.getClassId()));

        section.setSectionName(request.getSectionName());
        section.setCapacity(request.getCapacity());
        section.setSchoolClass(schoolClass);

        Section updatedSection = sectionRepository.save(section);

        return mapToResponse(updatedSection);
    }

    @Override
    public void deleteSection(Long id) {

        Section section = sectionRepository.findById(id)
                .orElseThrow(() ->
                        new ResorceNotFoundException("Section not found with id : " + id));

        sectionRepository.delete(section);
    }

    @Override
    public Page<SectionResponse> getSections(int page, int size, String sortBy) {

        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));

        return sectionRepository.findAll(pageable)
                .map(this::mapToResponse);
    }

    private SectionResponse mapToResponse(Section section) {

        SectionResponse response = new SectionResponse();

        response.setId(section.getId());
        response.setSectionName(section.getSectionName());
        response.setCapacity(section.getCapacity());
        response.setStatus(section.getStatus());
        response.setClassName(section.getSchoolClass().getClassName());
        

        return response;
    }
}