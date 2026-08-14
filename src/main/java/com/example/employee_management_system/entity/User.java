package com.example.employee_management_system.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Entity
@Table(name="users")
@Data
public class User {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
private Integer id;
	@NotNull
private String name;
	@Email
private String email;
	@Min(value=6)
private String password;
private String role;
private boolean verifield;
private String Otp;
private LocalDateTime otpExpir;
public String getOtp() {
	return Otp;
}
public void setOtp(String otp) {
	Otp = otp;
}
public LocalDateTime getOtpExpir() {
	return otpExpir;
}
public void setOtpExpir(LocalDateTime otpExpir) {
	this.otpExpir = otpExpir;
}
public Integer getId() {
	return id;
}
public void setId(Integer id) {
	this.id = id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getEmail() {
	return email;
}
public void setEmail(String email) {
	this.email = email;
}
public String getPassword() {
	return password;
}
public void setPassword(String password) {
	this.password = password;
}
public String getRole() {
	return role;
}
public void setRole(String role) {
	this.role = role;
}
public boolean isVerifield() {
	return verifield;
}
public void setVerifield(boolean verifield) {
	this.verifield = verifield;
}


	}
