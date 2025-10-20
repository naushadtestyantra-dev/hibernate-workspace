package com.ty.jdbc_first;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class UpdateProduct {
	public static void main(String[] args) {
		String url ="jdbc:postgresql://localhost:5433/shop";
		String user ="postgres";
		String pwd ="test";
		try {
			//step 1: load or register driver
			Class.forName("org.postgresql.Driver");
			//step 2:create connection
			Connection con =DriverManager.getConnection(url, user, pwd);
			
		    String sql ="UPDATE product set name='marker' where pid=101";
		    
		    // step 3:create connection
		    Statement stm =con.createStatement();
		    
		    //step 4:execute query
		    stm.execute(sql);
		    
		    //step 5: close connection
		    con.close();
		    System.out.println("data is updated...");
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
		}catch(SQLException e) {
			e.printStackTrace();
		}
		
	}

}
