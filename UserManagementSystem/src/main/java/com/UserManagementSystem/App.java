package com.UserManagementSystem;

import java.util.Scanner;

import com.DAO.UserDetailsDAOImpl;
import com.service.UserDetailsService;
import com.service.UserDetailsServiceImpl;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	UserDetailsService userdetails=new UserDetailsServiceImpl();
    	Scanner sc=new Scanner(System.in);
    	System.out.println("Enter 1 for User Registration");
    	System.out.println("Enter 2 for user Login");
    	System.out.println("Enter 3 for update user password");
    	System.out.println("Enter 4 for Get ALL User Details");
    	System.out.println("Enter 5 for Insert Admin DEtails");
    	System.out.println("Enter 6 for get Admin Details");
    	System.out.println("Enter 7 for get All USer Details By Using Mobilen Number");
    	System.out.println("Enter 8 for get All USer Details By Using gender");
    	int choice=sc.nextInt();
    	switch (choice) {
    	case 1:System.out.println("user registration successfull");
			   userdetails.userRegistration();
			break;
		case 2:System.out.println("user login successfull");
		       userdetails.userLogin();
		       break;
		case 3:System.out.println("Update User password ");
		       userdetails.updatePasswordOfTheUserByUsingMobileNumber();
		       break;
		case 4:System.out.println("get all user Details");
		       userdetails.getAllUserDetails();
		       break;
		case 5:System.out.println("insert Admin Details successfull");
		       userdetails.insertAdminDetails();
		       break;
		case 6:System.out.println("Get Admin Details successfull");
	       userdetails.getAdminDetails();
		case 7:System.out.println("Get User Details Successfull");
		   userdetails.getAllUserDetailsUsingMobileNumber();
	       break;
		case 8:System.out.println("Get User Details Successfull");
		   userdetails.getUserDetailsUsingGender();
		default:
			break;
		}  		
    }
}
// write a hipernate program to delete the recoord of the user if the user name is dinga