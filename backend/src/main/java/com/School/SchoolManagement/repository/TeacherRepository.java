package com.School.SchoolManagement.repository;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.School.SchoolManagement.entity.Teacher;

public interface TeacherRepository extends JpaRepository<Teacher, Long> {

    boolean existsByEmail(String email);

    Optional<Teacher> findByEmail(String email);

    Optional<Teacher> findByTeacherId(String teacherId);

    // Search
    List<Teacher> findByFirstNameContainingIgnoreCase(String firstName);

    Optional<Teacher> findByEmailIgnoreCase(String email);

    Optional<Teacher> findByTeacherIdIgnoreCase(String teacherId);
}