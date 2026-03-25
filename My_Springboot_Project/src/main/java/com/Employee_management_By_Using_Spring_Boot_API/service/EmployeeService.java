   package com.Employee_management_By_Using_Spring_Boot_API.service;

import java.util.List;

import com.Employee_management_By_Using_Spring_Boot_API.entity.employee;

public interface EmployeeService {
	public employee saveEmployee(employee emp);
	public employee updateEmployee(employee emp);
	public void deleteEmployee(employee emp);
	public employee findById(Long id);
	public List<employee>findAll();

}
