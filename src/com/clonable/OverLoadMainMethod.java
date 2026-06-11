package com.clonable;

public class OverLoadMainMethod {
	
	
	public static void main(int[] args) {
		System.out.println("main method with int args");
	}
	public static void main(String[] args) {
		System.out.println("main method with string args");
	}
	public static String main(long[] args) {
		System.out.println("main method with string args");
		return"";
	}
	
}
