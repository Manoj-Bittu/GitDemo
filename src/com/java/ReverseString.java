package com.java;

public class ReverseString {

	public static void main(String[] args) {
		String str = "1234";
		reverseString(str);
	} 
	
	public static void reverseString(String str) {
		for(int i=str.length()-1;i>=0;i--) {
		System.out.print(str.charAt(i));	
		}
	}

}
