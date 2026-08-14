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
	
	private UserService userservice;
	private OtpVerifiedService otpverifiedservice;
	
	public UserController(UserService userservice,OtpVerifiedService otpverifiedservice)
	{    this.userservice=userservice;
		this.otpverifiedservice=otpverifiedservice;
	}

 @PostMapping("/register")
 public String registerRequest(@RequestBody RegisterRequest registerRequest)
 {
	 return userservice.Register(registerRequest);
 }
 @PostMapping("/verify-otp")
 public void otpVerification(@RequestBody VerifiedOtpRequest verifiedotprequest)
 {
	 otpverifiedservice.otpVerification(verifiedotprequest);
 }

		 }
