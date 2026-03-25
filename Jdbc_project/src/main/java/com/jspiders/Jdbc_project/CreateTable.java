package com.jspiders.Jdbc_project;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class CreateTable {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_m70", "root", "root");
            System.out.println("Connection Established Successfully...");
            Statement st = con.createStatement();
            String query = "CREATE TABLE IF NOT EXISTS vehicledetails ("
                    + "vehicleType VARCHAR(10),"
                    + "vehicleBrand VARCHAR(15),"
                    + "vehicleModel VARCHAR(10),"
                    + "vehicleColor VARCHAR(10),"
                    + "vehiclePrice DOUBLE,"
                    + "vehicleEngineType VARCHAR(15))";
            st.execute(query);
            System.out.println("Table 'vehicledetails' is ready...");
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
