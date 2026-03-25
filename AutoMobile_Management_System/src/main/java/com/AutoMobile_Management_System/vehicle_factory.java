package com.AutoMobile_Management_System;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class vehicle_factory implements AutoMobile {
	public static  Connection getConnection() throws ClassNotFoundException, SQLException
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con =DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_m70","root","root");
		return con;
	}

	@Override
	public void addVehicle() {
		try {
			Connection con=getConnection();
			String query="insert into AutoMobile values(?,?,?,?,?,?)";
			PreparedStatement ps =con.prepareStatement(query);
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter the Vehicle Type");
			String vehicleType=sc.next();
			System.out.println("Enter the Vehicle Brand");
			String vehicleBrand=sc.next();
			System.out.println("Enter the Vehicle color");
			String vehicleColor=sc.next();
			System.out.println("Enter the Vehicle price");
			double vehiclePrice=sc.nextDouble();
			System.out.println("Enter the Vehicle model");
			String vehicleModel=sc.next();
			System.out.println("Enter the Engine Type");
			String engineType=sc.next();
			
			ps.setString(1, vehicleType);
			
			ps.setString(2, vehicleBrand);
			ps.setString(3,vehicleColor );
			ps.setDouble(4, vehiclePrice);
			ps.setString(5, vehicleModel);
			ps.setString(6, engineType);
			
			ps.executeUpdate(query);
			
			
		}
		catch(Exception e)
		{
			
		}
		
	}

	@Override
	public void updateVehicle() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deleteVehicle() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void displayAllVehicles() {
		// TODO Auto-generated method stub
		
	}
	
}
