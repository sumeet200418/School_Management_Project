package com.School.SchoolManagement.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.School.SchoolManagement.dto.SectionRequest;
import com.School.SchoolManagement.dto.SectionResponse;

public interface SectionService {

    SectionResponse addSection(SectionRequest request);

    List<SectionResponse> getAllSections();

    SectionResponse getSectionById(Long id);

    SectionResponse updateSection(Long id, SectionRequest request);

    void deleteSection(Long id);

    Page<SectionResponse> getSections(int page, int size, String sortBy);

}
