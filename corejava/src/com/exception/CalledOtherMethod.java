package com.exception;

public class CalledOtherMethod
{
	public void m1()
	{
		m2();
	}
	void m2()
	{
		m3();
	}
	void m3()
	{
	System.out.println(10/0);	
	}
	public static void main(String[] args)
	{
		CalledOtherMethod cMethod=new CalledOtherMethod();
		
		cMethod.m1();
	}
}
