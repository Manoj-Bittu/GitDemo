package com.collections;

import java.util.ArrayList;

public class Demo1 {

	public static void main(String[] args) {
		ArrayList<Integer> a = new ArrayList<Integer>();
		a.add(1);
		a.add(3);
		System.out.println(a);
		a.remove(0);
		System.out.println(a);
	}

}
