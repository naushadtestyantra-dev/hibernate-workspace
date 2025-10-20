package com.ty.jdbc_first;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConnectionPartD {
	public static void main(String[] args) {
		
		try {
			FileInputStream fileInputStream = new FileInputStream("db_connection.properties");
			Properties properties = new Properties();
			properties.load(fileInputStream);
			String url=properties.getProperty("url");
			String driverClassPath=properties.getProperty("driverClassPath");
			//step 1:load or register driver
			Class.forName(driverClassPath);
			
			//step 2:create connection
			
			Connection con = DriverManager.getConnection(url, properties); 
			System.out.println("connection is created.."+con);
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
		} catch (FileNotFoundException e) {
			
			e.printStackTrace();
		} catch (IOException e) {
			
			e.printStackTrace();
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
	}

}
