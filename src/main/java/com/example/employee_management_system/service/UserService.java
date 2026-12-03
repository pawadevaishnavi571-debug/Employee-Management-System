
package com.example.employee_management_system.service;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.employee_management_system.dto.RegisterRequest;
import com.example.employee_management_system.entity.User;
import com.example.employee_management_system.repository.UserRepository;
import com.example.employee_management_system.util.OtpGenerator;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final EmailService emailService;
    private final PasswordEncoder passwordEncoder;

    public UserService(
            UserRepository userRepository,
            EmailService emailService,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.emailService = emailService;
        this.passwordEncoder = passwordEncoder;
    }

    public String Register(RegisterRequest registerRequest) {

        if (registerRequest == null ||
            registerRequest.getName() == null ||
            registerRequest.getEmail() == null ||
            registerRequest.getPassword() == null ||
            registerRequest.getName().isBlank() ||
            registerRequest.getEmail().isBlank() ||
            registerRequest.getPassword().length() < 6) {

            return "Please provide valid registration details";
        }

        String email = registerRequest.getEmail()
                .trim().toLowerCase();

        Optional<User> existingUser =
                userRepository.findByEmail(email);

        if (existingUser.isPresent()) {
            return "Email already exists";
        }

        User user = new User();

        user.setName(registerRequest.getName().trim());
        user.setEmail(email);

        // Encrypt password before saving
        user.setPassword(
                passwordEncoder.encode(registerRequest.getPassword())
        );

        user.setRole("USER");
        user.setVerifield(false);

        String otp = OtpGenerator.generateOtp();

        user.setOtp(otp);
        user.setOtpExpir(LocalDateTime.now().plusMinutes(6));

        userRepository.save(user);

        emailService.Sendotp(email, otp);

        return "OTP sent successfully";
    }
}

	
