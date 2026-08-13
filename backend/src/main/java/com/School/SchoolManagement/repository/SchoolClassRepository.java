package com.School.SchoolManagement.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.School.SchoolManagement.entity.SchoolClass;

public interface SchoolClassRepository extends JpaRepository<SchoolClass, Long> {

    boolean existsByClassName(String className);

    Optional<SchoolClass> findByClassName(String className);
}
