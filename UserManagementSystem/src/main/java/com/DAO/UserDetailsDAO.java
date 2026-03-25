package com.DAO;

import com.entity.AdminDetails;
import com.entity.UserDetails;

public interface UserDetailsDAO {
	
	void insertUserDetails(UserDetails userDetails);
	void updatePasswordOfTheUserMobileNumber();
	void deleteRecordOfTheUsername();
	void updatePasswordOfTheUserByUsingMobileNumber(String password, long mobileNumber);
	void getUserDetailsByUsingMobileNumAndEmailId(String email,long mobilenum);
	void getAllUserDetails();
	void insertAdminDetails(AdminDetails adminDetails);
	boolean getAdminDetailsUsingEmailIdAndPassword(String adminEmailId,String adminPassword);
	void getAllUserDetailsByUsingMobileNumber1(long mobilenumber);
	void getUserDetailsByUsingGender(String gender);
}
