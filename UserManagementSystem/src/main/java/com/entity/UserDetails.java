package com.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;

@NamedQueries({@NamedQuery(name="getalluserDetails",query="select user from UserDetails user"),
	@NamedQuery(name="getalluserDetailsByUsingMobileNumber",query="select user from UserDetails user where user.mobilenumber=?1"),
	@NamedQuery(name="getalluserDetailsByUsingGender",query="select user from UserDetails user where user.gender=?1")})
@Entity
public class UserDetails {
	@Id
	@Column(name = "User_Id")
	private int userid;
	@Column(name="User_Name",nullable=false)
	private String username;
	@Column(name="User_Emailid",nullable=false,unique=true)
	private String useremailid;
	@Column(name="User_Password",nullable=false,unique=true)
	private String userpassword;
	@Column(name="User_MobileNumber",nullable=false,unique=true)
	private long mobilenumber;
	@Column(name="User_gender",nullable=false)
	private String gender;
	@Column(name="User_Address",nullable=false)
	private String address;


	
	

	public UserDetails()
	{
		System.out.println("JVM called");
	}

	public UserDetails(int userid, String username, String useremailid, String userpassword, long mobilenumber,
			String gender, String address) {
		super();
		this.userid = userid;
		this.username = username;
		this.useremailid = useremailid;
		this.userpassword = userpassword;
		this.mobilenumber = mobilenumber;
		this.gender = gender;
		this.address = address;
	}

	@Override
	public String toString() {
		return "UserDetails [userid=" + userid + ", username=" + username + ", useremailid=" + useremailid
				+ ", userpassword=" + userpassword + ", mobilenumber=" + mobilenumber + ", gender=" + gender
				+ ", address=" + address + "]";
	}

	public int getUserid() {
		return userid;
	}

	public void setUserid(int userid) {
		this.userid = userid;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getUseremailid() {
		return useremailid;
	}

	public void setUseremailid(String useremailid) {
		this.useremailid = useremailid;
	}

	public String getUserpassword() {
		return userpassword;
	}

	public void setUserpassword(String userpassword) {
		this.userpassword = userpassword;
	}

	public long getMobilenumber() {
		return mobilenumber;
	}

	public void setMobilenumber(long mobilenumber) {
		this.mobilenumber = mobilenumber;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}
	

}
