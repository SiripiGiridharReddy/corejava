package com.logical;

public class StringReverse {
	public static void main(String[] args) {

		String string = "Giri";
		String reverse = "";
		char ch;
		for (int i=0 ; i <string.length(); i++) {
			ch=string.charAt(i);
			reverse=ch+reverse;
		}
		System.out.println(reverse);

	}
}
