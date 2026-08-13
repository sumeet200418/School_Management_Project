package com.School.SchoolManagement.repository;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.School.SchoolManagement.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByStudentId(String studentId);

    Optional<Student> findByEmail(String email);

    boolean existsByEmail(String email);

    // Search by First Name
    List<Student> findByFirstNameContainingIgnoreCase(String firstName);

    // Search by Email
    Optional<Student> findByEmailIgnoreCase(String email);

    // Search by Student Id
    Optional<Student> findByStudentIdIgnoreCase(String studentId);

}
