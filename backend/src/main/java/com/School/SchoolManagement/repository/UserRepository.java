package com.School.SchoolManagement.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.School.SchoolManagement.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
	

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);
    
    

}
