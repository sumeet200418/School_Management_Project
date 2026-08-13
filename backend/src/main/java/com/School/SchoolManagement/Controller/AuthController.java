package com.School.SchoolManagement.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.School.SchoolManagement.dto.AuthResponse;
import com.School.SchoolManagement.dto.LoginRequest;
import com.School.SchoolManagement.dto.RegistrationRequest;

import com.School.SchoolManagement.service.Authservice;

import jakarta.validation.Valid;
@RestController
@RequestMapping("/api/auth")
public class AuthController {
	
    @Autowired
    private Authservice authService;

    @PostMapping("/register")
    public ResponseEntity<String> register(  @Valid @RequestBody RegistrationRequest request) {

        return ResponseEntity.ok(authService.register(request));

    }
    
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @RequestBody LoginRequest request) {

        return ResponseEntity.ok(authService.login(request));

    }

}
