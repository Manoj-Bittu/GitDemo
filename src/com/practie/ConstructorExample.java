package com.practie;

public class ConstructorExample {

	int age;
	
	private ConstructorExample() {
		age=30;
	}
	
	public static void main(String[]args) {
		ConstructorExample co = new ConstructorExample();
		System.out.println(co.age);
		StaticBlock s = new StaticBlock();
	}
}
