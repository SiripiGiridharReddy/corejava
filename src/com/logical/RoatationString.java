package com.logical;

public class RoatationString {
	public static void main(String[] args) {
		String st1 = "avajava";
		String st2 = "javaava";
		if (st1.length() != st2.length()) {
			System.out.println("not a roatation");
		}
		String st3 = st1 + st1;
		if (st3.contains(st2))
			System.out.println("string is a roatation");
		else
			System.out.println("not a roatation");
	}
}
