package com.ty.jdbc_first;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DemoExecuteQueryMethod {
	public static void main(String[] args) {
		String url="jdbc:postgresql://localhost:5433/shop";
		String user="postgres";
		String pwd="test";
		try {
			Class.forName("org.postgresql.Driver");
			Connection con =DriverManager.getConnection(url, user, pwd);
			String sql ="INSERT INTO product VALUES(?,?,?)";
			PreparedStatement pstm =con.prepareStatement(sql);
			pstm.setInt(1, 888);
			pstm.setString(2, "cpu");
			pstm.setDouble(3, 6789);
			pstm.executeQuery();
			System.out.println("data is saved");
			con.close();
		} catch (ClassNotFoundException e) {
			
			e.printStackTrace();
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
	}
	

}
