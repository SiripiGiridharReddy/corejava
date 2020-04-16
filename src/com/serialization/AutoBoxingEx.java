package com.serialization;

public class AutoBoxingEx
{
public static void main(String[] args)
{
	int ii=33;
	Integer io=Integer.valueOf(ii);
	System.out.println(io.toString());
	System.out.println("convert wrapper to primitive");
int i=	io.intValue();
System.out.println(i);
}
}
