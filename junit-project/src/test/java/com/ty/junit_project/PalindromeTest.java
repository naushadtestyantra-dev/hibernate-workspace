package com.ty.junit_project;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class PalindromeTest {

	@Test
	void test() {
		Palindrome p = new Palindrome();
		String inp="tap";
		//boolean exp=true;
		//assertEquals(exp,p.isPalindrome(inp) );
		assertTrue(p.isPalindrome(inp));
	}

}
