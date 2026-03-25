package com.jspiders.Jdbc_project;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class RectriveData {
	public static void main(String[] args) {
		try
		{
            Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:/jdbc_m70", "root", "root");
			
			Statement st=con.createStatement();
			String  query ="select * from m70";
//			if(st.execute(query))
//			{
//				ResultSet result = st.getResultSet();
//				while(result.next())
//				{
//					System.out.println(result.getInt(1)+" "+ result.getString(2)+" "+result.getInt(3)+ " "+result.getString(4)+" "+result.getString(5)+" "+result.getString(6));
//				}
//			}
			ResultSet result = st.executeQuery(query);
			while(result.next())
				{
					System.out.println(result.getInt(1)+" "+ result.getString(2)+" "+result.getInt(3)+ " "+result.getString(4)+" "+result.getString(5)+" "+result.getString(6));
				}
			con.close();			
			
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}

}
