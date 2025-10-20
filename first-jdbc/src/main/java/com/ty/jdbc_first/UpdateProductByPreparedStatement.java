package com.ty.jdbc_first;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UpdateProductByPreparedStatement{
	public static void main(String[] args) {
		String url ="jdbc:postgresql://localhost:5433/shop";
		String user="postgres";
		String pwd ="test";
				
		try {
			//step 1:load or register driver
			Class.forName("org.postgresql.Driver");
			//step 2:create connection
			Connection con =DriverManager.getConnection(url,user,pwd) ;
			String sql ="UPDATE product set name=? WHERE pid=?";
			
			//create prepared statement
			PreparedStatement pstm=con.prepareStatement(sql);
			//set the values using parameter
			pstm.setString(1, "notebook");
			pstm.setInt(2, 102);
			
			//step 4:execute query
			pstm.execute();
			
			//step 5: close connection
			con.close();
			System.out.println("product is updated ....");
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}

}
