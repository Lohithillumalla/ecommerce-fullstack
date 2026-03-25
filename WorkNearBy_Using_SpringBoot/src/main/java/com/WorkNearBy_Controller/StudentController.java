package com.WorkNearBy_Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.WorkNearBy_Model.Student;
import com.WorkNearBy_Repository.StudentRepository;

@RestController
public class StudentController {
	
	@Autowired
	private StudentRepository studentRepository;
	
	@GetMapping("/get")
	public String showSignupPage(Model model)
	{
		return "sign up";
	}
	
	
	@PostMapping("/insert")
	public String signup(@ModelAttribute Student student)
	{
		studentRepository.save(student);
		
		return "success";
		
	}

}
