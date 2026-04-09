package com.java;

/**
 * Java Program to remove all special characters from the string
 */
public class RemoveSpecialCharacters {

	public static void main(String[] args) {
		String str = "H*el@lo#$% Ja~va%$#^&";
		System.out.println(removeSpecialCharacters(str));
	}

	public static String removeSpecialCharacters(String str) {
		String newStr = str.replaceAll("[@#$%^&*~]", "");
		return newStr;
	}

}
