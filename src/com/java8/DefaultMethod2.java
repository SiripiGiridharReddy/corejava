package com.java8;

public class DefaultMethod2 implements Interface1,Interface2 {
	
//	@Override
//	public	 void defaultm1() {
//		System.out.println("default m1() -in child class");
//	}
	
	
	public static void main(String[] args) {
//		Interface1 i=new DefaultMethod2();
		Interface2 d=new DefaultMethod2();
		d.defaultm1();
		
		//static method calling in interface
		
//		Interface1.staticm1();
	}

}
