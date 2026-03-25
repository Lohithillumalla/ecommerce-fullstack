
package com.model;

public class Customer {
	private int id;
	private String name;
	private String emailid;
	
//	public void Customer()
//	{
//		
//	}

//	public Customer(int id, String name, String emailid) {
//		super();
//		this.id = id;
//		this.name = name;
//		this.emailid = emailid;
//	}

	@Override
	public String toString() {
		return "Customer [id=" + id + ", name=" + name + ", emailid=" + emailid + "]";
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

	public String getEmailid() {
		return emailid;
	}

	public void setEmailid(String emailid) {
		this.emailid = emailid;
	}
	public void customerDetails()
	{
		System.out.println("Id"+id);
		System.out.println("Name:"+ name);
		System.out.println("EmailId"+emailid);
	}
	

}
