package com.ty.jdbc_first;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DemoFunctionCall {
	public static void main(String[] args) {
		String url ="jdbc:postgresql://localhost:5433/procedure_db";
		String user="postgres";
		String pwd="test";
		try {
			Class.forName("org.postgresql.Driver");
			
			Connection con = DriverManager.getConnection(url, user, pwd); 
			
			CallableStatement cstm = con.prepareCall("select count_by_name(?)");
			cstm.setString(1, "Naushad");
			ResultSet rs =cstm.executeQuery();
			rs.next();
			int result =rs.getInt(1);
			System.out.println(result);
			con.close();
			
		} catch (ClassNotFoundException | SQLException e) {
		
			e.printStackTrace();
		}
	}

}
