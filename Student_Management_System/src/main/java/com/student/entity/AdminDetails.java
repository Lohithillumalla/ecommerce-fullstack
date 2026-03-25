package com.student.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class AdminDetails {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String adminemailid;
	private String password;
	private String role;
	public AdminDetails() {
		
	}
	public AdminDetails(int id, String adminemailid, String password, String role) {
		super();
		this.id = id;
		this.adminemailid = adminemailid;
		this.password = password;
		this.role = role;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getAdminemailid() {
		return adminemailid;
	}
	public void setAdminemailid(String adminemailid) {
		this.adminemailid = adminemailid;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	
	@Override
	public String toString() {
		return "AdminDetails [id=" + id + ", adminemailid=" + adminemailid + ", password=" + password + ", role=" + role
				+ "]";
	}

	
	

}
