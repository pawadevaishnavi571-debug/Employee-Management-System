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

    public String otpVerification(VerifiedOtpRequest verifiedOtpRequest) {

        Optional<User> optional =
                userRepository.findByEmail(verifiedOtpRequest.getEmail());

        if (optional.isPresent()) {

            User user = optional.get();

            // Check OTP
            if (!user.getOtp().equals(verifiedOtpRequest.getOtp())) {
                return "Invalid OTP";
            }

            // Check OTP expiry
            if (LocalDateTime.now().isAfter(user.getOtpExpir())) {
                return "OTP got expired";
            }

            // Verify user
            user.setVerifield(true);
            user.setOtp(null);
            user.setOtpExpir(null);

            userRepository.save(user);

            return "OTP verified successfully";
        }

        return "User not found";
    }
}