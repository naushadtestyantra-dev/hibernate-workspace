package com.ty.student_management_system.controller;

import java.util.List;

import com.ty.student_management_system.dao.StudentDao;
import com.ty.student_management_system.entity.Student;

public class StudentController{
	public static void main(String[] args) {
		Student std= new Student();
		StudentDao dao = new StudentDao();
		
		/**
		 * 		
				std.setSid(103);
				std.setName("Martin");
				std.setEmail("martin@gmail.com");
				std.setGender("male");
		
		
				boolean b =dao.insertStudent(std);
				if(b) {
					System.out.println("data is inserted...");
				}else {
					System.out.println("data is not inserted..."); 
				}
		 *
		 */
		
		
          /**
           * 		boolean result =dao.updateStudent(101, "john");
		            if(result) {
			        System.out.println("data is updated...");
		            } else {
			        System.out.println("data is not updated.....");
		            }
           */
		
           /**
            * 		List<Student> students=dao.getAllStudent();
		for(Student stds:students) {
			System.out.println(stds.getSid());
			System.out.println(stds.getName());
			System.out.println(stds.getGender());
			System.out.println(stds.getEmail());
			System.out.println("-----------------------------");
		}
            */
		
	   /**
	    * 
	    * 	Student std1=dao.getStudentByID(101);
		if(std1!=null) {
			System.out.println(std1.getSid());
			System.out.println(std1.getName());
			System.out.println(std1.getGender());
			System.out.println(std1.getEmail());
		}else {
			System.out.println("given id is not found...");
		}
	    * 
	    */
		
	boolean b =	dao.removeStudentById(101);
	if(b) {
		System.out.println("data is deleted ");
	}else {
		System.out.println("data given id not found...");
	}
		
		
		
	}
}


