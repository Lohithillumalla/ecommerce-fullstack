package com.model;

public class UserDetails {
	private int userId;
	private String name;
	private String emailId;
	public Address address;
	
	public UserDetails()
	{
		
	}

	public UserDetails(int userId, String name, String emailId, Address address) {
		super();
		this.userId = userId;
		this.name = name;
		this.emailId = emailId;
		this.address = address;
	}

	@Override
	public String toString() {
		return "UserDetails [userId=" + userId + ", name=" + name + ", emailId=" + emailId + ", address=" + address
				+ "]";
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}

	
	
	

}
