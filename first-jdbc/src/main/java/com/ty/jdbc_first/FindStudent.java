package com.ty.jdbc_first;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class FindStudent{
	public static void main(String[] args) {
		String url ="jdbc:postgresql://localhost:5433/shop";
		String user ="postgres";
		String pwd="test";
	   
		try {
			//step 1:load or register driver
			Class.forName("org.postgresql.Driver");
			//step 2:create connection
			Connection con=DriverManager.getConnection(url, user, pwd);
			
			String sql ="SELECT * from product";
			//step 3:create statement
			Statement stm=con.createStatement();
			
			//step 4: execute query
			ResultSet set=stm.executeQuery(sql);
			
			while(set.next()) {
				int  pid =set.getInt(1);
				String name =set.getString(2);
				double cost=set.getDouble(3);
			    System.out.println("PID :"+pid);
			    System.out.println("Name :"+name);
			    System.out.println("Cost :"+cost);
				System.out.println("==================");
				
			}
			
			
		}catch(ClassNotFoundException e){
			e.printStackTrace();
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}

}
