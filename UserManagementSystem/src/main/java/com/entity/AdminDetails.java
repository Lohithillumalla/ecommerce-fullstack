package com.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class AdminDetails {
	@Id
	@Column(name="Admin_id")
	private int adminId;
	@Column(name="Admin_EmailId",nullable=false,unique=true)
	private String emailId;
	@Column(name="Admin_Password",nullable=false,unique=true)
	private String password;
	@Column(name="Admin_Role",nullable=false,unique=true)
	private String roleOfAdmin;
	
	public AdminDetails() {
		
	}
    
	public AdminDetails(int adminId, String emailId, String password, String roleOfAdmin) {
		super();
		this.adminId = adminId;
		this.emailId = emailId;
		this.password = password;
		this.roleOfAdmin = roleOfAdmin;
	}

	@Override
	public String toString() {
		return "AdminDetails [adminId=" + adminId + ", emailId=" + emailId + ", password=" + password + ", roleOfAdmin="
				+ roleOfAdmin + "]";
	}

	public int getAdminId() {
		return adminId;
	}

	public void setAdminId(int adminId) {
		this.adminId = adminId;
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

	public String getRoleOfAdmin() {
		return roleOfAdmin;
	}

	public void setRoleOfAdmin(String roleOfAdmin) {
		this.roleOfAdmin = roleOfAdmin;
	}
	
	

}
