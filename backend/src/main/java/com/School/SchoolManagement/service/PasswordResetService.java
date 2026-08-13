package com.School.SchoolManagement.service;

import com.School.SchoolManagement.dto.ForgotPasswordRequest;
import com.School.SchoolManagement.dto.ResetPasswordRequest;

public interface PasswordResetService {

    void sendOtp(ForgotPasswordRequest request);

    void resetPassword(ResetPasswordRequest request);

}
