package com.java8;

interface Int1{
	
	public static void m1() {
		System.out.println("m1 method");
	}
	
}
public class DefaultMethod implements Int1{

	public static void main(String[] args) {
		Int1.m1();
	}
}
