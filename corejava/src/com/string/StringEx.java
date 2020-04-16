package com.string;

public class StringEx {
	public static void main(String[] args) {
		
		String s="   java string split method by jav atpoint     ";
//		System.out.println(s.trim());
//		System.out.println(s.indexOf(16));

		
		String[] words=s.split("\\s");
		for (String string : words) {
			System.out.println(string);
		}
	}
}
