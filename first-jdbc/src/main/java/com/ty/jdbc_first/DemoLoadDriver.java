package com.ty.jdbc_first;

public class DemoLoadDriver {
	public static void main(String[] args) {
		try {
			Class.forName("org.postgresql.Driver");
			System.out.println("driver is loaded...");
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
		}
	}

}
