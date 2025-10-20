package com.ty.student_management_system.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.ty.student_management_system.connection.GetConnectionObject;
import com.ty.student_management_system.entity.Student;

public class StudentDao {
	public boolean insertStudent(Student std) {
		Connection con = GetConnectionObject.getConnection();

		String sql = "INSERT INTO student VALUES(?,?,?,?)";

		try {
			PreparedStatement pstm = con.prepareStatement(sql);
			pstm.setInt(1, std.getSid());
			pstm.setString(2, std.getName());
			pstm.setString(3, std.getEmail());
			pstm.setString(4, std.getGender());

			int b = pstm.executeUpdate();
			return b > 0;
		} catch (SQLException e) {

			e.printStackTrace();
		}

		return false;

	}

	public boolean updateStudent(int sid, String name) {
		Connection con = GetConnectionObject.getConnection();
		String sql = "UPDATE student set name=? where sid=?";

		try {
			PreparedStatement pstm = con.prepareStatement(sql);
			pstm.setString(1, name);
			pstm.setInt(2, sid);

			int b = pstm.executeUpdate();
			return b > 0;
		} catch (SQLException e) {

			e.printStackTrace();
		}

		return false;
	}

	public List<Student> getAllStudent() {
		Connection con = GetConnectionObject.getConnection();
		List<Student> student = new ArrayList<>();
		String sql = "SELECT * FROM student";

		try {
			PreparedStatement pstm = con.prepareStatement(sql);
			ResultSet rs = pstm.executeQuery();
			while (rs.next()) {
				Student std = new Student();
				std.setSid(rs.getInt(1));
				std.setName(rs.getString(2));
				std.setEmail(rs.getString(3));
				std.setGender(rs.getString(4));
				student.add(std);

			}
		} catch (SQLException e) {

			e.printStackTrace();
		}

		return student;
	}

	public Student getStudentByID(int id) {
		Connection con = GetConnectionObject.getConnection();
		Student student = null;
		String sql = "SELECT * from student where sid=?";

		try {
			PreparedStatement pstm = con.prepareStatement(sql);
			pstm.setInt(1, id);

			ResultSet rs = pstm.executeQuery();
			while (rs.next()) {
				student = new Student();
				student.setSid(rs.getInt(1));
				student.setName(rs.getString(2));
				student.setEmail(rs.getString(3));
				student.setGender(rs.getString(4));
			}
		} catch (SQLException e) {

			e.printStackTrace();
		}

		return student;
	}

	public boolean removeStudentById(int id) {
		Connection con = GetConnectionObject.getConnection();
		String sql = "DELETE FROM student where sid=?";

		try {
			PreparedStatement pstm = con.prepareStatement(sql);
			pstm.setInt(1, id);
			int b = pstm.executeUpdate();
			return b > 0;
		} catch (SQLException e) {

			e.printStackTrace();
		}
		return false;
	}

}
