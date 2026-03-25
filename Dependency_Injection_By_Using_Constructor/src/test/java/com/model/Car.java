package com.model;

public class Car {
	private String carNumber;
	private String carColour;
	private String carName;
	private double carPrice;
	private Engine engine;
	
	public Car()
	{
		
	}

	public Car(String carNumber, String carColour, String carName, double carPrice, Engine engine) {
		super();
		this.carNumber = carNumber;
		this.carColour = carColour;
		this.carName = carName;
		this.carPrice = carPrice;
		this.engine = engine;
	}

	@Override
	public String toString() {
		return "Car [carNumber=" + carNumber + ", carColour=" + carColour + ", carName=" + carName + ", carPrice="
				+ carPrice + ", engine=" + engine + "]";
	}

	
	

}
