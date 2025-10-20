package com.ty.jdbc_first;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Savepoint;
import java.sql.Statement;

public class TransactionManagement {
	public static void main(String[] args) {
		String url="jdbc:postgresql://localhost:5433/ticket";
		String user="postgres";
		String pwd="test";
		try {
			Class.forName("org.postgresql.Driver");
			Connection con=DriverManager.getConnection(url, user, pwd);
			String sql1="INSERT INTO booking_info VALUES(101,'AIR-IND','BLR','DELHI')";
			
			String sql2="INSERT INTO passenger_info VALUES(201,'Naushad',23,'male')";
			String sql3="INSERT INTO passenger_info VALUES(202,'arzu',23,'female')";
			String sql4="INSERT INTO passenger_info VALUES(203,'saniya',23,'male')";
			String sql5="INSERT INTO payment_info VALUES(302,101,200537,10000,'REQUESTED')";
			con.setAutoCommit(false);
			Statement stm1= con.createStatement();
			stm1.execute(sql1);
			Savepoint sp =con.setSavepoint();
			
			Statement stm2= con.createStatement();
			stm2.execute(sql2);
			
			Statement stm3= con.createStatement();
			stm3.execute(sql3);
			
			Statement stm4= con.createStatement();
			stm4.execute(sql4);
			
			if(PayementGateWay.isSuccess()) {
				Statement stm5= con.createStatement();
				stm5.execute(sql5);
				con.commit();
				System.out.println("data is inserted.....");
			}else {
				con.rollback(sp);
				con.commit();
				System.out.println("data is not inserted...");
			}
			
			con.close();
			
			
			
		}catch(ClassNotFoundException |SQLException e) {
			e.printStackTrace();
		}
	}

}
