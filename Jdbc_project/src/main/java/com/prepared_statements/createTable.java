package com.prepared_statements;

import java.util.Scanner;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class createTable {
	public static void main(String[] args) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			 String url="jdbc:mysql://localhost:3306/jdbc_m70";
		        String userName="root";
		        String password="root";
		        Connection con=DriverManager.getConnection(url, userName, password);
		        System.out.println("connction eatablished successfully");
		        
		       
		        Scanner sc=new Scanner(System.in);
		        
		        String query="insert into m70 values(?,?,?,?,?,?)";
		        System.out.println("Enter the ID");
		        int id=sc.nextInt();
		        System.out.println("Enter the name");
		        String name=sc.next();
		        System.out.println("Enter the age");
		        int age=sc.nextInt();
		        System.out.println("Enter the gender");
		        String gender=sc.next();
		        System.out.println("Enter the mobileNumber");
		        String mobileNumber=sc.next();
		        System.out.println("Enter the EmailId");
		        String emailId=sc.next();
		        
		        PreparedStatement ps=con.prepareStatement(query);
		        ps.setInt(1,id);
		        ps.setString(2, name);
		        ps.setInt(3, age);
		        ps.setString(4, gender);
		        ps.setString(5,mobileNumber);
		        ps.setString(6, emailId);
		        
		        ps.executeUpdate();
		        
		        System.out.println("query executed successfully");
		        
		        con.close();
		        
			
		} catch (Exception e) {
			
		}
	}

}
