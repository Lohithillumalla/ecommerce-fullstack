package com.student.DAO;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.student.entity.AdminDetails;
import com.student.repository.AdminRepository;
@Component
public class AdminDAO {
	@Autowired
	AdminRepository adminRepository;
	public AdminDetails insertAdminDetails(AdminDetails adminDetails) {
		return adminRepository.save(adminDetails);
	}
	public List<AdminDetails> selectAllAdminDetails() {
		List<AdminDetails> listofadmindetails=adminRepository.findAll();
		return listofadmindetails;
	}
	
	public AdminDetails updateAdminDetails(AdminDetails adminDetails)
	{
		return adminRepository.save(adminDetails);
		
	}
	public void deleteAdminDetailsUsingId(int id)
	{
		adminRepository.deleteById(id);
	}
	
}
