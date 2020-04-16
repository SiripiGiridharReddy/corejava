package com.string;
class Emp
{
	int empId;
	String empName;

	public Emp(int empId, String empName)
	{
		super();
		this.empId = empId;
		this.empName = empName;
	}
	public String toString()
	{
		return "Emp="+ "empId="+empId+"empname["+empName;
	}
}

public class ToStringEx extends Object
{

	public static void main(String[] args)
	{
		Emp e=new Emp(12, "giri");
		System.out.println(e);
		
		ToStringEx st = new ToStringEx();
		System.out.println(st);
		System.out.println(st.toString());
		// returns classname@hsash code
	}
}
