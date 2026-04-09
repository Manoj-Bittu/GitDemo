package com.java;

public class ReplaceSpecialCharacter {

	public static void main(String[] args) {
		String str = "Hello@Java";
		System.out.println(replaceSpecialChaacter(str));
	}

	public static String replaceSpecialChaacter(String str) {
		String newStr = str.replace("@", "-");
		return newStr;
	}

}
