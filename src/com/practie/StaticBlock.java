package com.practie;

public class StaticBlock {
	
	public static void demo(){
		System.out.println("block-1");
	}
	
	static {
		System.out.println("block-2");
	}

	static {
		System.out.println("block-3");
	}
}
