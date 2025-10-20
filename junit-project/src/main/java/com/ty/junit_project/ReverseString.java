package com.ty.junit_project;

public class ReverseString {
	
	public String revserseString(String str) {
		String temp="";
		for(int i =0;i<str.length();i++) {
			char ch =str.charAt(i);
			temp =ch+temp;
		}
		return temp;
	}
	

}
