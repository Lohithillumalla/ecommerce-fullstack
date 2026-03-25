package com.model;

public class UserInformation {
	private int userId;
	private String name;
	private long mobileNumber;
	private Address address;
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		System.out.println("Setter  id method");
		this.userId = userId;
	}
	public String getName() {

		return name;
	}
	public void setName(String name) {
		System.out.println("Setter name method");
		this.name = name;
	}
	
	@Override
	public String toString() {
		return "UserInformation [userId=" + userId + ", name=" + name + ", mobileNumber=" + mobileNumber + ", address="
				+ address + "]";
	}
	public long getMobileNumber() {
		return mobileNumber;
	}
	public void setMobileNumber(long mobileNumber) {
		System.out.println("Setter mobile method");
		this.mobileNumber = mobileNumber;
	}
	public Address getAddress() {
		return address;
	}
	public void setAddress(Address address) {
		this.address = address;
	}
	

}
