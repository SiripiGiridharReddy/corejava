package com.serialization;

public class WrapperClasstoString
{

	public static void main(String[] args)
	{
		Integer io=new Integer("222");
		Integer i=new Integer(555);
		System.out.println(io);
		System.out.println(i);//wrapper class Object
		System.out.println(io+i);
String s=io.toString();
String s2=i.toString();
		System.out.println(s+s2);
		System.out.println("============");
		
		int o=Integer.valueOf(888);
//		System.out.println(o.toString());
		
	}
}
