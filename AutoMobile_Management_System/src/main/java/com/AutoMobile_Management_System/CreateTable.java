package com.AutoMobile_Management_System;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class CreateTable {
public static void main(String[] args) {
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			
			 String url="jdbc:mysql://localhost:3306/jdbc_m70";
		        String userName="root";
		        String password="root";
		        Connection con=DriverManager.getConnection(url, userName, password);
		        System.out.println("connction eatablished successfully");
			
			 Statement st=con.createStatement();
			
			 String query="create table AutoMobile ( vehicleType varchar(10), vehicleBrand varchar(10), vehicleColour varchar(10), vehiclePrice double(10,2), vehicleModel varchar, engineType varchar(10))";
			 st.execute(query);
			
			System.out.println("Ececuted succesfully");
			
			con.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		
	}

}
