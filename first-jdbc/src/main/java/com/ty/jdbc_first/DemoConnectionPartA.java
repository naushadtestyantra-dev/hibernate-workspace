package com.ty.jdbc_first;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DemoConnectionPartA {
	public static void main(String[] args) {
		try {
			//step 1:load or register driver
			Class.forName("org.postgresql.Driver");
			//step 2:create connection
				
			Connection con =DriverManager.getConnection("jdbc:postgresql://localhost:5433/shop","postgres", "test");
			System.out.println("connection is created..."+con);
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}

}
