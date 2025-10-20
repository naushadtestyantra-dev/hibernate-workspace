package com.ty.jdbc_first;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DemoExecuteUpdateMethodFindProduct {
	public static void main(String[] args) {
		String url="jdbc:postgresql://localhost:5433/shop";
		String user="postgres";
		String pwd="test";
		try {
			Class.forName("org.postgresql.Driver");
			Connection con =DriverManager.getConnection(url, user, pwd);
			String sql ="SELECT * FROM product";
			PreparedStatement pstm = con.prepareStatement(sql);
			int b =pstm.executeUpdate();
			System.out.println(b);
			con.close();
			
		} catch (ClassNotFoundException | SQLException e) {
			
			e.printStackTrace();
		}
	}

}
