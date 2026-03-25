package com.Employee_management_By_Using_Spring_Boot_API.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Employee_management_By_Using_Spring_Boot_API.entity.employee;

public interface EmployeeRepository extends JpaRepository<employee, Long> {

}
