package com.variables;

class Static1{
//	1.static variable posible to override
//	2.static methods only posible to overload
	public static int x=12;
	public static void getInteger(int x,int y){
		System.out.println("Static1_CLS:"+x*y);
	}
	public static void getInteger(int x,int y,int z){
		System.out.println("Static1_CLS:"+(x*y)+z);
	}
}
public class StaticEx extends Static1{
	public static int x;
	public static void getInteger(int x,int y){
		System.out.println(x+y);
	}
	public static void main(String[] args) {
		Static1 p=new StaticEx();
//		Static1.x=33;
		p.x=21;
		System.out.println(Static1.x);
		StaticEx StaticEx=new StaticEx();
		p.getInteger(1, 2, 3);
	}
}
