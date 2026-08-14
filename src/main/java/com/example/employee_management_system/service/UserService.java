package com.example.employee_management_system.service;
import java.time.LocalDateTime;
import java.util.Optional;

import com.example.employee_management_system.entity.User;
import com.example.employee_management_system.repository.UserRepository;
import com.example.employee_management_system.util.OtpGenerator;
import com.example.employee_management_system.dto.RegisterRequest;

import org.springframework.stereotype.Service;

@Service
public class UserService {

	private UserRepository userrepository;
	private EmailService emailService;
	
	
	public UserService(UserRepository userrepository, EmailService emailService) {
		this.userrepository = userrepository;
		this.emailService = emailService;
	}


	public String Register(RegisterRequest registerRequest) {
		Optional<User> ou=userrepository.findByEmail(registerRequest.getEmail());
		if(ou.isPresent())
		{
			return "emaailid already exists";
		}
		else
		{
			User user=new User();
			user.setName(registerRequest.getName());
			user.setEmail(registerRequest.getEmail());
			user.setPassword(registerRequest.getPassword());
			user.setRole("RoLE_USER");
			user.setVerifield(false);
			String otp=OtpGenerator.generateOtp();
			user.setOtp(otp);
			
			user.setOtpExpir(LocalDateTime.now().plusMinutes(6));
			userrepository.save(user);
			
			emailService.Sendotp(registerRequest.getEmail(), otp);
			return "otp sent";
		}
	}

	}
	
