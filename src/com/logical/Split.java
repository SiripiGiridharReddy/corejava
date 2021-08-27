package com.logical;

public class Split {
	public static void main(String[] args) {
		String s = "giri exception chennai";
		String[] str = s.split(" ");
		for (String st : str) {
			System.out.println(st);
		}
	}
}
