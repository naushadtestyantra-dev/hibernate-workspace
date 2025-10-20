package com.ty.jdbc_first;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DemoBatchExecution {
	public static void main(String[] args) {
		String url ="jdbc:postgresql://localhost:5433/shop";
		String user="postgres";
		String pwd="test";
		try {
			Class.forName("org.postgresql.Driver");
			Connection con =DriverManager.getConnection(url, user, pwd); 
			String sql ="INSERT INTO product VALUES(?,?,?)";
			PreparedStatement pstm = con.prepareStatement(sql);
			
			pstm.setInt(1, 401);
			pstm.setString(2,"headphone");
			pstm.setDouble(3,3223);
			
			pstm.addBatch();
			

			pstm.setInt(1, 402);
			pstm.setString(2,"headphone");
			pstm.setDouble(3,3223);
			
			pstm.addBatch();
			

			pstm.setInt(1, 403);
			pstm.setString(2,"headphone");
			pstm.setDouble(3,3223);
			
			pstm.addBatch();
			

			pstm.setInt(1, 404);
			pstm.setString(2,"headphone");
			pstm.setDouble(3,3223);
			
			pstm.addBatch();
			

			pstm.setInt(1, 405);
			pstm.setString(2,"headphone");
			pstm.setDouble(3,3223);
			
			pstm.addBatch();
			
			int[] b=pstm.executeBatch();
			System.out.println("----------");
			for(int num :b) {
				System.out.println(num);
			}
			con.close();
			System.out.println("data inserted....");
		} catch (ClassNotFoundException | SQLException e) {
			
			e.printStackTrace();
		}
	}

}
