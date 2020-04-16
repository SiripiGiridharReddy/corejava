package com.exception;
public class AssignmentEx
{
	int age;
	String name;
	public AssignmentEx(int age, String name)throws Exception
	{
		super();
		if(this.age>5)//4<5
		{
			throw new AgedException("not eligible for school");
			}
		else
		{
			throw new  AgedException("eligible for school");
		}
	}
	

	public static void main(String[] args) throws Exception
	{
		AssignmentEx e=new AssignmentEx(12, "welcom");
//		AssignmentEx e1=new AssignmentEx(4, "welcom");
		
	}
}
class AgedException extends Exception
{
public AgedException(String st)	
{
super(st);	
}
}