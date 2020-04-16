package com.exception;
public class ExitMethod
{
	public static void main(String[] args) throws ArithmeticException
	{
		try
		{
			System.out.println("try");
			System.exit(0);
		} catch (Exception e)
		{
			System.out.println("catch");
			// TODO: handle exception
		}
		finally{
			System.out.println("catch");
			
		}
	}
}
