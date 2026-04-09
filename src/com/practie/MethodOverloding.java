package com.practie;

public class MethodOverloding {
	public int findArea(int i, int j) {
		int result = i*j;
		return result;
	}
	
	public int findArea(int a, int b, int c) {
		int result = a*b*c;
		return result;
	}
	public static void main(String[] args) {
		MethodOverloding mo = new MethodOverloding();
		int res1=mo.findArea(3, 4);
		System.out.println(res1);
		int res2=mo.findArea(2, 3, 5);
		System.out.println(res2);
		
	}

}
