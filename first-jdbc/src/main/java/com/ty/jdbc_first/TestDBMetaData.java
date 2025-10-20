package com.ty.jdbc_first;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.SQLException;

public class TestDBMetaData {
	public static void main(String[] args) {
		String url="jdbc:postgresql://localhost:5433/shop";
		String user="postgres";
		String pwd="test";
		try {
			Class.forName("org.postgresql.Driver");
			Connection con =DriverManager.getConnection(url, user, pwd);
			DatabaseMetaData dbm=con.getMetaData();
			String u =dbm.getUserName();
			System.out.println(u);
			String dn=dbm.getDriverName();
			System.out.println(dn);
			
			String dv=dbm.getDriverVersion();
			System.out.println(dv);
		}catch(ClassNotFoundException |SQLException e) {
			e.printStackTrace();
		}
	}

}
