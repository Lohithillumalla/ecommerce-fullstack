package com.jspiders.Jdbc_project;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class UpdateClass {
	public static void main(String[] args) {
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:/jdbc_m70", "root", "root");
			System.out.println("connction establish sucessfully");
			
			Statement st=con.createStatement();
			
			String query="update m70 set name='vinod' where id=101";
//			st.execute(query);
			st.executeUpdate(query);
			
			System.out.println("query executed successfulyy");
			
			con.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}

}
