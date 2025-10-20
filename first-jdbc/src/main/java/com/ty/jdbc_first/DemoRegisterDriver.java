package com.ty.jdbc_first;

import java.sql.DriverManager;
import java.sql.SQLException;

import org.postgresql.Driver;

public class DemoRegisterDriver {
	public static void main(String[] args) {
		Driver driver = new Driver();
		try {
			DriverManager.registerDriver(driver);
			System.out.println("driver is register....");
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
	}

}
