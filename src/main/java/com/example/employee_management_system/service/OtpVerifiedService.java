
package com.example.employee_management_system.service;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.employee_management_system.dto.VerifiedOtpRequest;
import com.example.employee_management_system.entity.User;
import com.example.employee_management_system.repository.UserRepository;

@Service
public class OtpVerifiedService {

    private final UserRepository userRepository;

    public OtpVerifiedService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public String otpVerification(VerifiedOtpRequest request) {

        if (request == null ||
            request.getEmail() == null ||
            request.getOtp() == null ||
            request.getEmail().isBlank() ||
            request.getOtp().isBlank()) {
            return "Email and OTP are required";
        }

        Optional<User> optionalUser =
                userRepository.findByEmail(
                    request.getEmail().trim().toLowerCase()
                );

        if (optionalUser.isEmpty()) {
            return "User not found";
        }

        User user = optionalUser.get();

        if (user.isVerifield()) {
            return "Account is already verified";
        }

        if (user.getOtp() == null || user.getOtpExpir() == null) {
            return "OTP is invalid. Please register again";
        }

        if (!user.getOtp().equals(request.getOtp())) {
            return "Invalid OTP";
        }

        if (LocalDateTime.now().isAfter(user.getOtpExpir())) {
            return "OTP has expired";
        }

        user.setVerifield(true);
        user.setOtp(null);
        user.setOtpExpir(null);

        userRepository.save(user);

        return "OTP verified successfully";
    }
}
