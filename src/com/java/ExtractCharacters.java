package com.java;

public class ExtractCharacters {

	public static void main(String[] args) {
		String str = "selenium";
		int size = str.length();
		System.out.println(size);
		int counter = size - 4;
		System.out.println(counter);
		for (int i = counter; i < size; i++) {
			System.out.print(str.charAt(i));
		}
	}
//		printLast4Chars(str);		

}
