package com.ty.jdbc_first;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionObjectPartC {
	private static String url ="jdbc:postgresql://localhost:5433/shop";
	private static String user ="postgres";
	private static String pwd ="test";
	private static String driverClassPath="org.postgresql.Driver";
	public static void main(String[] args) {
		
		try {
			//step 1:load or register driver
			Class.forName(driverClassPath);
			//step 2:create connection
			Connection con =DriverManager.getConnection(url, user, pwd);
			System.out.println("connection object is created..."+con);
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}catch(SQLException e) {
			e.printStackTrace();
		}
		
	}

}
