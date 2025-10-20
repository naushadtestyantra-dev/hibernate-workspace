package com.ty.student_management_system.dao;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import com.ty.student_management_system.entity.Student;

class StudentDaoTest {
	
	StudentDao dao = new StudentDao();

	@Test
	@Disabled("don't use this")
	void saveStudent() {
		Student std = new Student();
		std.setSid(907);
		std.setName("Naushad");
		std.setEmail("n@gmail.com");
		std.setGender("male");
		
		StudentDao dao = new StudentDao();
		
		//assertEquals(true, dao.insertStudent(std));
		assertTrue(dao.insertStudent(std));
		
	}
	@Test
	void findStudentObject() {
		Student s =dao.getStudentByID(909);
		assertEquals("Naushad",s.getName());
	}

}
