package com.ty.jdbc_first;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DemoConnectionPartB {
	public static void main(String[] args) {
		String url ="jdbc:postgresql://localhost:5433/shop?user=postgres&password=test";
		try{
			//step 1:load or register Driver
			Class.forName("org.postgresql.Driver");
			//step 2:create connection
			Connection con =DriverManager.getConnection(url);
			System.out.println("connection is created.."+con);
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
	}

}
