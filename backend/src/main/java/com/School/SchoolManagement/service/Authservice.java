package com.School.SchoolManagement.service;

import org.springframework.stereotype.Service;

import com.School.SchoolManagement.dto.AuthResponse;
import com.School.SchoolManagement.dto.LoginRequest;
import com.School.SchoolManagement.dto.RegistrationRequest;

public interface Authservice {
	
	 String register(RegistrationRequest request);
	 
	 AuthResponse login(LoginRequest request);

}
