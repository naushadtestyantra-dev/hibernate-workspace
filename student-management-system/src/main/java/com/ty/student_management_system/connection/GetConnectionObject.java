package com.ty.student_management_system.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class GetConnectionObject {
	public static Connection getConnection() {
		Connection con=null;
		String url="jdbc:postgresql://localhost:5433/school";
		String user="postgres";
		String pwd="test";
		try {
			Class.forName("org.postgresql.Driver");
			con=DriverManager.getConnection(url, user, pwd);
		} catch (ClassNotFoundException |SQLException e) {
			
			e.printStackTrace();
		}
		
		return con;
		
	}

}
