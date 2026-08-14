package com.example.employee_management_system.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
	private final JavaMailSender javaMailSender;
	
	public EmailService(JavaMailSender javaMailSender)
	{
	this.javaMailSender=javaMailSender;
	}
  public void Sendotp(String toemail,String otp)
  {
	  SimpleMailMessage simpleMailMessage=new SimpleMailMessage();
	  simpleMailMessage.setTo(toemail);
	  simpleMailMessage.setSubject("otp verified");
	  simpleMailMessage.setText("your otp is"+" "+otp);
	  
	  javaMailSender.send(simpleMailMessage);
  }
}
