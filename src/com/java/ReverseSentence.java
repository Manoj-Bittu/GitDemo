package com.java;

public class ReverseSentence {

	public static void main(String[] args) {
		String str = "Hello Java Programm";
		printReverseSentence(str);
	}

	public static void printReverseSentence(String str) {
		String[] strSplit = str.split("\\s");
		for (int i = strSplit.length - 1; i >= 0; i--) {
			System.out.print(strSplit[i] + " ");
		}
	}

}
