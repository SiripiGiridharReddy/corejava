package com.variables;
class B extends Covarient
{
	B m1()
	{return this;}
	
	void message()
	{
		System.out.println("covarient");}
	
}
public class Covarient
{
	Covarient m1()
	{
		return this;
	}
	public static void main(String[] args)
	{
		B b=new B();
		b.m1().message();
		
	}
}