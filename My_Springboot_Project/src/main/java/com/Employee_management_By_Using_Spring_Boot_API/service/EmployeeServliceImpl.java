package com.Employee_management_By_Using_Spring_Boot_API.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.Employee_management_By_Using_Spring_Boot_API.entity.employee;
import com.Employee_management_By_Using_Spring_Boot_API.repository.EmployeeRepository;
@Service
public class EmployeeServliceImpl implements EmployeeService {
	
	private EmployeeRepository employeeRepository;

	@Override
	public employee saveEmployee(employee emp) {
		// TODO Auto-generated method stub
		return employeeRepository.save(emp);
	}

	@Override
	public employee updateEmployee(employee emp) {
		// TODO Auto-generated method stub
		return employeeRepository.save(emp);
	}

	@Override
	public void deleteEmployee(employee emp) {
		// TODO Auto-generated method stub
	 employeeRepository.delete(emp);;
	}

	@Override
	public employee findById(Long id) {
		// TODO Auto-generated method stub
		return employeeRepository.findById(id).get();

	}

	@Override
	public List<employee> findAll() {
		// TODO Auto-generated method stub
		return employeeRepository.findAll();
	}

}
