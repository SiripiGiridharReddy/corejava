package com.variables;

public class Variable
{

	static int stno=12;
	
	int stno1;
	String stname;
	void m1(int i,String s)
	{
		stno1=i;
		stname=s;
		System.out.println(i+s);
	}
	@SuppressWarnings("static-access")
	public static void main(String[] args)
	{
		Variable v=new Variable();
		v.m1(11, "giri");
		v.m1(45, "reddy");
	
		Variable v1=new Variable();
		v1.stno=15;
		System.out.println("ovearid"+Variable.stno);
		Variable v2=new Variable();
		System.out.println(Variable.stno);
		
		
		
	}
	
}
