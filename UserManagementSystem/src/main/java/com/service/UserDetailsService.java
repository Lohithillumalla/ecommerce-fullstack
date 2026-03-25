package com.service;

public interface UserDetailsService {
	void userRegistration();
   void updatePasswordOfTheUserByUsingMobileNumber();
   void userLogin();
   void getAllUserDetails();
   void insertAdminDetails();
   void getAdminDetails();
   void getAllUserDetailsUsingMobileNumber();
   void getUserDetailsUsingGender();
}
