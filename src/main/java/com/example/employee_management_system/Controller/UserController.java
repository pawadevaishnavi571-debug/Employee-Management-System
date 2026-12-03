
package com.example.employee_management_system.Controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.employee_management_system.dto.RegisterRequest;
import com.example.employee_management_system.dto.VerifiedOtpRequest;
import com.example.employee_management_system.service.OtpVerifiedService;
import com.example.employee_management_system.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;
    private final OtpVerifiedService otpVerifiedService;

    public UserController(
            UserService userService,
            OtpVerifiedService otpVerifiedService) {
        this.userService = userService;
        this.otpVerifiedService = otpVerifiedService;
    }

    @PostMapping("/register")
    public String registerRequest(
            @RequestBody RegisterRequest registerRequest) {
        return userService.Register(registerRequest);
    }

    @PostMapping("/verify-otp")
    public String otpVerification(
            @RequestBody VerifiedOtpRequest verifiedOtpRequest) {
        return otpVerifiedService.otpVerification(verifiedOtpRequest);
    }
}


