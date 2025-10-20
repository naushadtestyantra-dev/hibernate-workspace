package com.ty.jdbc_first;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class TestConnectionPool {
	public static void main(String[] args) {
		Connection con=ImplementationConnectionPool.getConnection();
		String sql ="INSERT INTO product VALUES(100,'OIL',576)";
		try {
			Statement stm =con.createStatement();
			stm.execute(sql);
			ImplementationConnectionPool.receiveConnection(con);
			System.out.println("data is inserted....");
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
	}   
	

}
