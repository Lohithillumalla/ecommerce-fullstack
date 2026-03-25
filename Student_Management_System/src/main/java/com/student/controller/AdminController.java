package com.student.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.student.DAO.AdminDAO;
import com.student.entity.AdminDetails;
@Controller
public class AdminController {
	@Autowired
	AdminDAO adminDAO;
	@RequestMapping("/adminregistrationpage")
	public String adminRegistrationpage()
	{
		return "AdminRegistration";
		
	}
	@RequestMapping("/adminregistration")
	public String adminregistration(AdminDetails adminDetails) {
		System.out.println(adminDetails);
		AdminDetails insertadmindetails=adminDAO.insertAdminDetails(adminDetails);
		if(insertadmindetails.getId()>0)
		{
			List<AdminDetails> allAdminDetails=adminDAO.selectAllAdminDetails();
			return "DisplayAdminDetails";
		}
		else {
			System.out.println(insertadmindetails);
		}
		return "";

	}
	@RequestMapping("/updateadmindetails")
	public String updateAdminDetails(AdminDetails adminDetails) {
		System.out.println(adminDetails);
		AdminDetails updateAdminDetails=adminDAO.updateAdminDetails(adminDetails);
		return "redirect:/alladmindetails";
	}
	@RequestMapping("/deletedadminbyusingid")
	public String deleteAdminDetails(@RequestParam("id") int adminid)
	{
		System.out.println(adminid);
		adminDAO.deleteAdminDetailsUsingId(adminid);
		return "redirect:/alladmindetails";
	}
}
