package com.School.SchoolManagement.serviceimpl;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.School.SchoolManagement.dto.AuthResponse;
import com.School.SchoolManagement.dto.LoginRequest;
import com.School.SchoolManagement.dto.RegistrationRequest;
import com.School.SchoolManagement.entity.User;
import com.School.SchoolManagement.repository.UserRepository;
import com.School.SchoolManagement.security.JwtService;
import com.School.SchoolManagement.service.Authservice;
@Service
public class AuthserviceImp implements Authservice{
	

	@Autowired
 private UserRepository userRepository;
	
    @Autowired
    private PasswordEncoder passwordEncoder;

    
    @Override
    public String register(RegistrationRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        User user = new User();

        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());

        // IMPORTANT
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        user.setRole(request.getRole());

        userRepository.save(user);

        return "Registration Successful";
    }
    
        
        
        @Autowired
        private AuthenticationManager authenticationManager;

        @Autowired
        private JwtService jwtService;
        
        
        @Override
        public AuthResponse login(LoginRequest request) {

            authenticationManager.authenticate(

                    new UsernamePasswordAuthenticationToken(

                            request.getEmail(),
                            request.getPassword()

                    )

            );

            User user = userRepository.findByEmail(request.getEmail())
                    .orElseThrow(() -> new RuntimeException("User not found"));

            String token = jwtService.generateToken(user.getEmail());

            return new AuthResponse(token, "login successfull");

        }
    }

	
	
	
	
	
	
	
	
	
	
	


