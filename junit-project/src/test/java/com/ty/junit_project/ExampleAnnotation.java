package com.ty.junit_project;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ExampleAnnotation {
      
	  @BeforeAll
      public static void annotation1() {
		  System.out.println("this is before all");
	  }
	  @AfterAll
	  public static void annotation2() {
		  System.out.println("this is after all");
	  }
	  
	  @BeforeEach
	  public  void annotation3() {
		  System.out.println("this is before each");
	  }
	  
	  @AfterEach
	  public  void annotation() {
		  System.out.println("this is after each");
	  }
	  
	  @Test
	  void test() {
		  System.out.println("this is our test method");
	  }
	  @Test
	  void test1() {
		  System.out.println("this is our test1 method");
	  }
}
