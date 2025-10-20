package com.ty.junit_project;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

class CalculatorAppTest {
	 CalculatorApp ca = new CalculatorApp(); 
  @Test
  void add() {
	
	int inp1=10;
	int inp2=10;
	int expected=20;
	assertEquals(expected, ca.add(inp1, inp2));
	
  }
  @Test
  void sub() {
	  int inp1=10;
	  int inp2=20;
	  int excepted=-10;
	  assertEquals(excepted,ca.sub(inp1, inp2));
  }
  
  @Test
  @Disabled("this is also not taking part in testing")
  void multi() {
	  int inp1=10;
	  int inp2=20;
	  int excepted=200;
	  assertEquals(excepted,ca.multi(inp1, inp2));
  }
  
  @Test
  @Disabled("this is method is disable")
  void div() {
	  int inp1=20;
	  int inp2=0;
	  int excepted=1;
	  //assertEquals(excepted,ca.div(inp1, inp2));
	  assertThrows(ArithmeticException.class, ()->{ca.div(inp1, inp2);});
  }
  
  

}
