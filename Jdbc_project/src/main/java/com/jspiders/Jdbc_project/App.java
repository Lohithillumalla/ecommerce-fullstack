package com.jspiders.Jdbc_project;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ) throws ClassNotFoundException, SQLException
    {
    	//Load And register the Drivers
    	Class.forName("com.mysql.cj.jdbc.Driver");
        System.out.println( "Driver loaded succesfully" );
        
        //establish connection
        String url="jdbc:mysql://localhost:3306";
        String userName="root";
        String password="root";
        Connection con=DriverManager.getConnection(url, userName, password);
        System.out.println("connction eatablished successfully");
        
        //create the statement
        Statement st=con.createStatement();
        
        //excute the query
        String query="create database jdbc_m70";
        st.execute(query);
        
        //process the result
        System.out.println("query execute successfully");
        
        //close the connection
        
        con.close();
        
     }
}
