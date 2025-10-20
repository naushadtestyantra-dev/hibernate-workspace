package com.ty.jdbc_first;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DEmoExecuteMethod {
	public static void main(String[] args) {
		String url="jdbc:postgresql://localhost:5433/shop";
		String user ="postgres";
		String pwd="test";
		try {
			//step 1:load or register Driver
			Class.forName("org.postgresql.Driver");
			//step 2:create connection
			Connection con =DriverManager.getConnection(url, user, pwd);
			
			String sql ="INSERT INTO product VALUES(?,?,?)";
			//step 3: create preparedStatement
			
			PreparedStatement pstm=con.prepareStatement(sql);
			
			pstm.setInt(1, 701);
			pstm.setString(2, "charger");
			pstm.setDouble(3, 9987);
			
			boolean b =pstm.execute();
			
			//step 5:close connection
			System.out.println(b);
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
		}catch(SQLException e ) {
			e.printStackTrace();
		}
	} 
	

}
