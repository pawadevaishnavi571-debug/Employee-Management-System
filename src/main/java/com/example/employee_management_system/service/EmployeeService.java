package com.example.employee_management_system.service;

import org.springframework.stereotype.Service;

import com.example.employee_management_system.entity.Employee;
import com.example.employee_management_system.repository.EmployeeRepository;

@Service
public class EmployeeService {
 
private EmployeeRepository employeeRepository;

public EmployeeService(EmployeeRepository employeeRepository)
{
	this.employeeRepository=employeeRepository;
}
public String CreateEmployee(Employee employee)
{
	employeeRepository.save(employee);
	return "employee data inserted";
}
}
