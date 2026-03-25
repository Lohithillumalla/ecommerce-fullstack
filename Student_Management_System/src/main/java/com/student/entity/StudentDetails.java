package com.student.entity;


import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
@Entity
public class StudentDetails {    
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String studentname;
	private String studentemailid;
	private String password;
	private long mobilenumber;
	private String stream;
	private String gender;
	private double percentage;
	
	public StudentDetails()
	{
		
	}

	public StudentDetails(String studentname, String studentemailid, String password, long mobilenumber, String stream,
			String gender, double percentage) {
		super();
		this.studentname = studentname;
		this.studentemailid = studentemailid;
		this.password = password;
		this.mobilenumber = mobilenumber;
		this.stream = stream;
		this.gender = gender;
		this.percentage = percentage;
	}

	public String getStudentname() {
		return studentname;
	}

	public void setStudentname(String studentname) {
		this.studentname = studentname;
	}

	public String getStudentemailid() {
		return studentemailid;
	}

	public void setStudentemailid(String studentemailid) {
		this.studentemailid = studentemailid;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public long getMobilenumber() {
		return mobilenumber;
	}

	public void setMobilenumber(long mobilenumber) {
		this.mobilenumber = mobilenumber;
	}

	public String getStream() {
		return stream;
	}

	public void setStream(String stream) {
		this.stream = stream;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public double getPercentage() {
		return percentage;
	}

	public void setPercentage(double percentage) {
		this.percentage = percentage;
	}

	@Override
	public String toString() {
		return "StudentDetails [studentname=" + studentname + ", studentemailid=" + studentemailid + ", password="
				+ password + ", mobilenumber=" + mobilenumber + ", stream=" + stream + ", gender=" + gender
				+ ", percentage=" + percentage + "]";
	}
	
}
