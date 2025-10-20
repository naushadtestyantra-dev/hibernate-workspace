package com.ty.jdbc_first;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class SaveTeacherRecords{
	public static void main(String[] args) {
		String url="jdbc:postgresql://localhost:5433/procedure_db";
		String user="postgres";
		String pwd="test";
		try {
			Class.forName("org.postgresql.Driver");
			Connection con =DriverManager.getConnection(url, user, pwd);
		    CallableStatement cstm=con.prepareCall("call create_teacher_record(?,?,?,?,?)");
		    cstm.setInt(1, 102);
		    cstm.setString(2, "martin");
		    cstm.setInt(3, 23);
		    cstm.setString(4, "m@gmail.com");
		    cstm.setInt(5, 98785);
		    
		    cstm.execute();
		    cstm.close();
		    System.out.println("data is inserted .....");
		    
		} catch (ClassNotFoundException | SQLException e) {
		
			e.printStackTrace();
		}
	}

}
