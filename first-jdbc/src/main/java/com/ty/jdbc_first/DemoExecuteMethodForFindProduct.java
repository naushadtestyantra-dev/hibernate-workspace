package com.ty.jdbc_first;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DemoExecuteMethodForFindProduct {
	public static void main(String[] args) {
		String url ="jdbc:postgresql://localhost:5433/shop";
		String user ="postgres";
		String pwd="test";
		try {
			Connection con=DriverManager.getConnection(url, user, pwd);
			String sql ="select * from product";
			PreparedStatement pstm = con.prepareStatement(sql);
			boolean b =pstm.execute();
			ResultSet rs =pstm.getResultSet();
			while(rs.next()){
				int pid =rs.getInt(1);
				System.out.println("pid :"+pid);
				System.out.println("=================");
			}
			con.close();
			System.out.println(b);
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
	}

}
