package com.jspiders.Jdbc_project;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class InsertData {
	public static void main(String[] args) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			 String url="jdbc:mysql://localhost:3306/jdbc_m70";
		        String userName="root";
		        String password="root";
		        Connection con=DriverManager.getConnection(url, userName, password);
		        System.out.println("connction eatablished successfully");
			
			 Statement st=con.createStatement();
			
			 String query="insert into m70 values(101,'lohith',23,'male','7893709312','lohith@gmail.com')";
			 st.execute(query);
			
			System.out.println("Executed succesfully");
			
			con.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}

}
