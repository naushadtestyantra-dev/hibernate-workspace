package com.ty.jdbc_first;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class SaveProductByPreparedStatement{
	public static void main(String[] args) {
		String url ="jdbc:postgresql://localhost:5433/shop";
		String user ="postgres";
		String pwd="test";
		try {
			//step 1:load or register driver
			Class.forName("org.postgresql.Driver");
			//step 2:create connection
			Connection con =DriverManager.getConnection(url,user, pwd); 
			
			String sql ="INSERT INTO product VALUES(?,?,?)";
			//step 3: create prepared statement
			PreparedStatement ps=con.prepareCall(sql);
			
			//step 4:set the values
			
			ps.setInt(1, 501);
			ps.setString(2, "book");
			ps.setDouble(3, 2324.3);
			//step 5:execute query
			ps.execute();
			
			//step 6: close connection
			
			con.close();
			System.out.println("data is inserted.......");
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}

}
