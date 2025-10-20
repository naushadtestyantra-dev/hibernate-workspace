package com.ty.jdbc_first;
import java.util.List;
import java.util.ArrayList;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ImplementationConnectionPool {
	
	private static List<Connection> conPool= new ArrayList<>();
	private static String url="jdbc:postgresql://localhost:5433/shop";
	private static String user="postgres";
	private static String pwd="test";
	private final static int POOL_SIZE=5;
	
	static {
		try {
			Class.forName("org.postgresql.Driver");
			for(int i =0;i<POOL_SIZE;i++) {
				Connection con=createConnection();
				conPool.add(con);
			}
		} catch (ClassNotFoundException e) {
			
			e.printStackTrace();
		}
	}
	
	//create a method to store the object
	
	private static Connection createConnection() {
		Connection con =null;
	    try {
			con=DriverManager.getConnection(url, user, pwd);
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
	    return con;
	}
	
	//create a method to return connection object
	
	public static Connection getConnection() {
		if(!conPool.isEmpty()) {
			return conPool.remove(0);
		}
		
		return createConnection();
	}
	
	//create a method to receive connection object and add into the list
	public static void receiveConnection(Connection connection) {
		if(conPool.size()<=POOL_SIZE) {
			conPool.add(connection);
		}else {
			try {
				connection.close();
			} catch (SQLException e) {
				
				e.printStackTrace();
			}
		}
	}
	

}
