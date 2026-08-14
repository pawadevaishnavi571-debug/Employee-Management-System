package com.example.employee_management_system.Controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.employee_management_system.entity.Employee;
import com.example.employee_management_system.service.EmployeeService;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
	private EmployeeService employeeservice;
	
	public EmployeeController(EmployeeService employeeService)
	{
		this.employeeservice=employeeService;
	}
	@PostMapping
	public String CreateEmployee(@RequestBody Employee employee)
	{
		return employeeservice.CreateEmployee(employee);
	}
}
