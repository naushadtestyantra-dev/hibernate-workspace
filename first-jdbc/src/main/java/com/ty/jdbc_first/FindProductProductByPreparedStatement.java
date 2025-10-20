package com.ty.jdbc_first;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class FindProductProductByPreparedStatement {
	public static void main(String[] args) {
		String url ="jdbc:postgresql://localhost:5433/shop";
		String user ="postgres";
		String pwd="test";
		try {
			//step 1:load or register driver
			Class.forName("org.postgresql.Driver");
			//step 2:create connection
			Connection con =DriverManager.getConnection(url, user, pwd);
			String sql ="SELECT * FROM product";
			
			//step 3:create prepared statement
			PreparedStatement pstm =con.prepareStatement(sql);
			//step 4:execute query
			ResultSet rs =pstm.executeQuery();
			while(rs.next()) {
				int pid =rs.getInt("pid");
				String name =rs.getString("name");
				double cost=rs.getDouble("cost");
				
				System.out.println("PID :"+pid);
				System.out.println("Name :"+name);
				System.out.println("Cost :"+cost);
				System.out.println("----------------------");
			}
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}

}
