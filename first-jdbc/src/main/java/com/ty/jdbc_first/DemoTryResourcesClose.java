package com.ty.jdbc_first;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DemoTryResourcesClose {
	public static void main(String[] args) {
		String url = "jdbc:postgresql://localhost:5433/shop";
		String user = "postgres";
		String pwd = "test";
		try {
			Class.forName("org.postgresql.Driver");
		} catch (ClassNotFoundException e) {

			e.printStackTrace();
		}

		try (

				Connection con = DriverManager.getConnection(url, user, pwd);
				Statement stm = con.createStatement();) {

				String sql = "insert into product values(555,'bike',67587)";
				stm.execute(sql);
				System.out.println("data is inserted...");

		} catch (SQLException e) {

			e.printStackTrace();
		}

	}

}
