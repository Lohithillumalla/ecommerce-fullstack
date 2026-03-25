package com.jspiders.Jdbc_project;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DeleteClass {
	public static void main(String[] args) {
		
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:/jdbc_m70", "root", "root");
			
			Statement st=con.createStatement();
			System.out.println("Connction established successfully");
			
			String query ="delete from m70 where id=101";
			st.execute(query);
			
			System.out.println("query executed successfully");
			
			con.close();			
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}

}
