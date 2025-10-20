package com.ty.jdbc_first;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DeleteProductByPreparedStatement {
	public static void main(String[] args) {
		String url="jdbc:postgresql://localhost:5433/shop";
		String user="postgres";
		String pwd ="test";
		try {
			//step 1:load or register driver
			Class.forName("org.postgresql.Driver");
			//step 2:create connection
			Connection con =DriverManager.getConnection(url, user, pwd);
			
			String sql ="DELETE FROM product WHERE pid=?";
			//step 3:create prepared statement
			
			PreparedStatement pstm =con.prepareStatement(sql);
			
			pstm.setInt(1, 102);
			
			//step 4:execute query
			pstm.execute();
			
			//step 5:close connection
			con.close();
			
			System.out.println("data is deleted.....");
			
			
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
		}catch(SQLException e ) {
			e.printStackTrace();
		}
	}

}
