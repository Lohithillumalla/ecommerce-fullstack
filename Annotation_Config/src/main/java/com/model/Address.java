package com.model;

public class Address {
	private int pin;
	private String city;
	private String state;
	
	public Address()
	{
		
	}

	public Address(int pin, String city, String state) {
		this.pin = pin;
		this.city = city;
		this.state = state;
	}

	public int getPin() {
		return pin;
	}

	public void setPin(int pin) {
		this.pin = pin;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	@Override
	public String toString() {
		return "Address [pin=" + pin + ", city=" + city + ", state=" + state + "]";
	}

	public static Address addressDetailsBean() {
		Address address=new Address();
		address.setPin(532218);
		address.setCity("palasa");
		address.setState("Andhra Pradesh");
		
		return address;
	}
	

}
