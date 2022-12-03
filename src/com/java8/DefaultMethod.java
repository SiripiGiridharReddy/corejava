package com.java8;

interface Interface2{
	default void defaultm1() {
		System.out.println("default m1()");
	}
	
	default void int2m2() {
		System.out.println("default mehtod in --Interface2");
	}
}

interface Interface1{
	
	default void defaultM2() {
		System.out.println("default m2()");
	}
	default void degaultM3() {
		System.out.println("default m3()");

	}
	
	public static void staticm1() {
		System.out.println("m1 static method--Interface1");
	}
	
}
public class DefaultMethod implements Interface1,Interface2{

	public static void main(String[] args) {
		Interface1 d=new DefaultMethod();
		d.defaultM2();//calling default method in interfce1
		
		Interface2 in=new DefaultMethod();
		in.int2m2();//calling default method in interfce2
		Interface1.staticm1();
		
	}
}
