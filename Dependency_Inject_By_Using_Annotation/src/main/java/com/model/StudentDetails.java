package com.model;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;

public class StudentDetails {
	@Value("${id}")
	private int studentId;
	@Value("${name}")
	private String studentname;
	@Value("7893709312")
	private long mobileNum;
	@Value("lohithillumalla@gmail.com")
	private String emailId;
	@Value("male")
	private String gender;
	@Value("75.6")
	private double percentage;
	@Value("Cse")
	private String stream;
	@Autowired
	private EducationDetails educationDetails;
	@Autowired
	private Date dateOfRegistration;
	    public void studentRegistrationDetails()
	    {
	    	System.out.println("Student Name:"+studentname);
	    	System.out.println("Student Mobile Number:"+mobileNum);
	    	System.out.println("Student College Name:"+educationDetails.getCollegename());
	    	System.out.println("Student Registration Date :"+ dateOfRegistration.getDate());
	    }
	
	@Override
	public String toString() {
		return "StudentDetails [studentId=" + studentId + ", studentname=" + studentname + ", mobileNum=" + mobileNum
				+ ", emailId=" + emailId + ", gender=" + gender + ", percentage=" + percentage + ", stream=" + stream
				+ ", educationDetails=" + educationDetails + "]";
	}
	
	
	
	

}
