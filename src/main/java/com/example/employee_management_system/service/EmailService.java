
package com.example.employee_management_system.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void Sendotp(String email, String otp) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(email);
        message.setSubject(
            "Employee Management System - OTP Verification"
        );

        message.setText(
            "Your OTP is: " + otp +
            "\nThis OTP is valid for 6 minutes."
        );

        mailSender.send(message);
    }
}




