package com.model;

public class Engine {
	private int noofpistons;
	private String typeofgns;
	private int horsepower;
	
	public Engine()
	{
		
	}
	public Engine(int noofpistons, String typeofgns, int horsepower) {
		
		this.noofpistons = noofpistons;
		this.typeofgns = typeofgns;
		this.horsepower = horsepower;
	}
	@Override
	public String toString() {
		return "Engine [noofpistons=" + noofpistons + ", typeofgns=" + typeofgns + ", horsepower=" + horsepower + "]";
	}
	
	

}
