package com.exception;
class ArtimaticCustomizedException extends Exception{
	public ArtimaticCustomizedException(String s) {
		super(s);
	}
}
public class CustomizedExceptionEx {
public static void main(String[] args) throws ArtimaticCustomizedException {
	int a=10;
	int v=0;
	try{
	System.out.println(a/v);
	}catch(ArithmeticException e)
	{
		throw new ArtimaticCustomizedException("arithmatic");
	}
	catch(Exception e)
	{
		System.out.println("exceptio occured in try block");
	}
	finally{
		System.out.println("finally block shoud be execute");
	}
}
}
