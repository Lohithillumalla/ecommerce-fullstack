package com.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="Student_details")
public class StudentDetails {
	@Id
	@Column(name="Student_id")
	private int id;
	@Column(name="Student_name",nullable=false,length=100)
	private String name;
	@Column(name="Student_gender",nullable=false,length=100)
	private String gender;
	@Column(name="Student_Email",nullable=false,length=1000)
	private String emailId;
	@Column(name="Student_Password",nullable=false,length=1000)
	private String password;
	@Column(name="Student_MobileNumber",nullable=false,length=10000)
	private Long mobileNumber;
	@Column(name="Student_Stream",nullable=false,length=1000)
	private String stream;
	@Column(name="Student_name",nullable=false,length=100)
	private String percentage;
	
	public StudentDetails()
	{
		
	}
	public StudentDetails(int id, String name, String gender, String emailId, String password, Long mobileNumber,
			String stream, String percentage) {
		super();
		this.id = id;
		this.name = name;
		this.gender = gender;
		this.emailId = emailId;
		this.password = password;
		this.mobileNumber = mobileNumber;
		this.stream = stream;
		this.percentage = percentage;
	}
	@Override
	public String toString() {
		return "StudentDetails [id=" + id + ", name=" + name + ", gender=" + gender + ", emailId=" + emailId
				+ ", password=" + password + ", mobileNumber=" + mobileNumber + ", stream=" + stream + ", percentage="
				+ percentage + "]";
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getEmailId() {
		return emailId;
	}
	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public Long getMobileNumber() {
		return mobileNumber;
	}
	public void setMobileNumber(Long mobileNumber) {
		this.mobileNumber = mobileNumber;
	}
	public String getStream() {
		return stream;
	}
	public void setStream(String stream) {
		this.stream = stream;
	}
	public String getPercentage() {
		return percentage;
	}
	public void setPercentage(String percentage) {
		this.percentage = percentage;
	}
	
	
}
