package com.ty.jdbc_first;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;

public class TestResultSetMetaData {
	public static void main(String[] args) {
		String url = "jdbc:postgresql://localhost:5433/shop";
		String user = "postgres";
		String pwd = "test";
		try {
			Class.forName("org.postgresql.Driver");
			Connection con = DriverManager.getConnection(url, user, pwd);
			String sql = "select * from product";
			Statement stm = con.createStatement();
			ResultSet rs = stm.executeQuery(sql);

			ResultSetMetaData rm = rs.getMetaData();

			int count = rm.getColumnCount();
			System.out.println(count);

			String name = rm.getColumnName(1);
			System.out.println(name);

		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}

	}

}
