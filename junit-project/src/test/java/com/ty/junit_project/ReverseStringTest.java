package com.ty.junit_project;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ReverseStringTest {

	@Test
	void test() {
		ReverseString rv = new ReverseString();
		String exp="olle";
		String input="hello";
		assertEquals(exp, rv.revserseString(input));
	}
                                                
}
