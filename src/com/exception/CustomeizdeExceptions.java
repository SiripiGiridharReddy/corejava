package com.exception;


public  class CustomeizdeExceptions
{
	int stNo;
String stName;
public CustomeizdeExceptions(int stNo, String stName)
{
	super();
	this.stNo = stNo;
	this.stName = stName;
}
public static void main(String[] args)  throws Exception,NegativeArraySizeException
{
	CustomeizdeExceptions nn=new CustomeizdeExceptions(10, "giri");
	
	if(nn.stNo>10)
	{
		System.out.println("valid age");
	}
	else throw new AgeLimitt("Age should be >10");
	
	
}
}