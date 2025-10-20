package com.ty.jdbc_first;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DemoExecuteUpdateMethod {
	public static void main(String[] args) {
		String url ="jdbc:postgresql://localhost:5433/shop";
		String user="postgres";
		String pwd="test";
		try {
			Class.forName("org.postgresql.Driver");
			Connection con =DriverManager.getConnection(url, user, pwd);
			String sql ="INSERT INTO product VALUES(?,?,?)";
			PreparedStatement pstm =con.prepareStatement(sql);
			pstm.setInt(1, 907);
			pstm.setString(2, "mouse");
			pstm.setDouble(3, 234);
			int result=pstm.executeUpdate();
			con.close();
			System.out.println(result);
		} catch (ClassNotFoundException | SQLException e) {
			
			e.printStackTrace();
		}
	}

}
