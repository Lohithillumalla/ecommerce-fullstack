package com.Employee_management_By_Using_Spring_Boot_API.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Employee_management_By_Using_Spring_Boot_API.entity.employee;
import com.Employee_management_By_Using_Spring_Boot_API.service.EmployeeService;

import ch.qos.logback.core.model.Model;


@RestController
public class HomeController {
	
	@Autowired
	private EmployeeService employeeService;
	
	@GetMapping
	public String insertEmployee(Model model)
	{
		employee emp=new employee();
		emp.setName("Vardha");
		emp.setDegignation("Btech");
		emp.setDept("It");
		emp.setExp(3);
		
		employee emp1=employeeService.saveEmployee(emp);
		String msg="Employee" + emp1.getName() + "Employee Id"+ emp1.getId()+ "is Saved Successfully";
		
		model.addAtribute();
		
		return ;
		
	}

}
