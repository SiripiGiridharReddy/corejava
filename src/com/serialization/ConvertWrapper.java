package com.serialization;

public class ConvertWrapper
{
public static void main(String[] args)
{
	System.out.println("primitive to String Object");
	int a=12;
	int b=11;
	System.out.println(a+b);
	String s=String.valueOf(a);
	String s1=String.valueOf(b);
	System.out.println(s+s1);
	Integer i=new Integer(111);
	Double d=i.doubleValue();
	System.out.println(d);
	
	
}
}
