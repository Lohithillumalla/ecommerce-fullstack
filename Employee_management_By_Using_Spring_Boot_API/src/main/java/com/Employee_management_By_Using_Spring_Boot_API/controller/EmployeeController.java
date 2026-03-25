package com.Employee_management_By_Using_Spring_Boot_API.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

/*
 * RestController it is the combination of @controller and @ResponseBody annotation 
 * It is used to specify he class is used to handle to the request and response
 * It is also used to give the response in the form of JSON objects
 * */


@RestController
public class EmployeeController {
	/* it is used to create the end point for the insertion operation */
	@PostMapping("/registration")
	public String insertEmployeeDetails() {
		return "Data Inserted";
	}

	/* it is used to create the end point for the selection operation */
	@GetMapping("/selectemployeedetails")
	public String selectEmployee() {
		return "Data Selected";
	}
	/* it is used to create the end point for the partial updation operation */
	@PutMapping("/updateemployees")
	public String updateEmployeeDetails() {
		return "Data Updated";
	}

	/* it is used to create the end point for the deletion operation */
	@DeleteMapping("/deleteemployee")
	public String deleteEmpoyee() {
		return "Data Deleted";
	}
}