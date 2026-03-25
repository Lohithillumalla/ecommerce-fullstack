package com.studentcontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.student.DAO.StudentDAO;
import com.student.entity.StudentDetails;

@Controller
public class StudentController 
{
	
//	@RequestMapping("/registration")
//	@ResponseBody
//	public String studentregistration(@RequestParam("sname") String name,@RequestParam("semailid") String emailid,
//			@RequestParam("spassword") String password ,@RequestParam("smobilenumber") long mobilenumber,
//			@RequestParam("sstream") String stream,@RequestParam("sgender") String gender,@RequestParam("spercentage") double percentage )
//
//    {
//		System.out.println(name);
//    	return "<center><table border=1><tr><th>Student Name</th>"
//    			+"<th>Email id</th><th>mobile number</th></tr>"
//    	+ "<tr><td>"+name+"</td><td>"+emailid+"</td><td>";
//    }
	
//	@ResponseBody
	@Autowired
	private StudentDAO studentDAO;
	@RequestMapping("/registration")
	public String studentregistration(StudentDetails studentDetails,Model model)
	{
		StudentDetails details=studentDAO.insertStudentDetails(studentDetails);
		model.addAttribute("studentDetails",details);
		return "DisplayStudentDetails";
	}
	@RequestMapping("/updatestudentdetails")
	@ResponseBody
    public String updatestudentdetails()
    {
    	return "updated sucessfully";
    }
	@RequestMapping("/deletedetails")  
	@ResponseBody
	public String deletestudentdetails()
	{
		return "deleted sucessfully";
	}
	@RequestMapping("/registrationpage")
  public String  studentRegistrationPage()
  {
	  return "StudentRegistration"; //name of jsp
  }

}