package com.School.SchoolManagement.dto;

import com.School.SchoolManagement.entity.Role;

import lombok.Data;
@Data
public class RegistrationRequest {
	private String fullName;
	private String email;
	private String password;
	private Role role;

}
