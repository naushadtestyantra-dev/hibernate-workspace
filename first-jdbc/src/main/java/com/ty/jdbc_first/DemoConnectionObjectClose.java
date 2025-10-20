package com.ty.jdbc_first;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DemoConnectionObjectClose {
	public static void main(String[] args) {
		String url ="jdbc:postgresql://localhost:5433/shop";
		String user="postgres";
		String pwd="test";
		Connection con =null;
		try {
			Class.forName("org.postgresql.Driver");
			con =DriverManager.getConnection(url, user, pwd);
			String sql ="insert into product values(444,'red pen',67)";
			Statement stm = con.createStatement();
			stm.execute(sql);
			System.out.println("data is inserted....");
		} catch (ClassNotFoundException | SQLException e) {
			
			e.printStackTrace();
		}finally {
			try {
				if(con!=null) {
					con.close();
				}
			} catch (SQLException e) {
				
				e.printStackTrace();
			}
		}
		
	}

}
