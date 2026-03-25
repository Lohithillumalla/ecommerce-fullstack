package com.service;

import java.util.Scanner;

//import com.DAO.AdminDetails;
import com.DAO.UserDetailsDAO;
import com.DAO.UserDetailsDAOImpl;
import com.entity.UserDetails;
import com.entity.AdminDetails;

public class UserDetailsServiceImpl implements UserDetailsService
{
	Scanner sc=new Scanner(System.in);
	UserDetailsDAO userDetailsDAO=new UserDetailsDAOImpl();

	@Override
	public void userRegistration() {
		
		System.out.println("Enter the User id");
		int id=sc.nextInt();
		System.out.println("Enter the User Name");
		String name=sc.next();
		System.out.println("Enter the User EmailId");
		String emailid=sc.next();
		System.out.println("Enter the User password");
		String password=sc.next();
		System.out.println("Enter the User MobileNumber");
		long mobilenumber=sc.nextLong();
		System.out.println("Enter the User gender");
		String gender=sc.next();
		System.out.println("Enter the User adderss");
		String address=sc.next();
		
		UserDetails userDetails=new UserDetails(id,name,emailid,password,mobilenumber,gender,address);
		userDetailsDAO.insertUserDetails(userDetails);
		
		
	}

	@Override
	public void updatePasswordOfTheUserByUsingMobileNumber() {
		System.out.println("Enter User New Password");
		String password=sc.next();
		System.out.println("Enter User Conform Password");
		String cPassword=sc.next();
		System.out.println("Enter User Mobile Number");
		long mobileNumber=sc.nextLong();
		
		userDetailsDAO.updatePasswordOfTheUserByUsingMobileNumber(password, mobileNumber);
		
	}

	@Override
	public void userLogin() {
		System.out.println("Enter your EmailId");
		String email=sc.next();
		System.out.println("Enter your mobileNumber");
		long mobilenum=sc.nextLong();
		userDetailsDAO.getUserDetailsByUsingMobileNumAndEmailId(email, mobilenum);
		
		
	}

	@Override
	public void getAllUserDetails() {
		userDetailsDAO.getAllUserDetails();
		
	}

	@Override
	public void insertAdminDetails() {
		System.out.println("Enter Admin id");
		int adminId=sc.nextInt();
		System.out.println("Enter Admin EmialId");
		String emailId=sc.next();
		System.out.println("Enter Admin Password");
		String adminpassword=sc.next();
		System.out.println("Enter Admin Role");
		String adminRole=sc.next();
		
		AdminDetails adminDetails=new AdminDetails(adminId,emailId,adminpassword,adminRole);
		userDetailsDAO.insertAdminDetails(adminDetails);	
		
	}

	@Override
	public void getAdminDetails() {
		System.out.println("Enter the Admin Email id");
		String adminEmailId=sc.next();
		System.out.println("Enter the admin Password");
		String adminPassword=sc.next();
		if( userDetailsDAO.getAdminDetailsUsingEmailIdAndPassword(adminEmailId, adminPassword))
		{
			System.out.println("Login Successfull");
			
			System.out.println("Enter \n 1.to get All User Details" 
					+ "\n 2.to get user details by using mobile number");
			switch(sc.nextInt())
			{
			case 1:userDetailsDAO.getAllUserDetails();
				break;
			case 2:
			default:
			}
		}
		else
		{
			System.out.println("Invalid User Details");
		}
		
	}

	@Override
	public void getAllUserDetailsUsingMobileNumber() {
		System.out.println("Enter User Mobile Number");
		long mobileNumber=sc.nextLong();
		userDetailsDAO.getAllUserDetailsByUsingMobileNumber1(mobileNumber);
		
	}

	@Override
	public void getUserDetailsUsingGender() {
		System.out.println("Enter your Gender");
		String gender=sc.next();
		userDetailsDAO.getUserDetailsByUsingGender(gender);
		
	}

}
