package com.exception;
public class UserDefinedException
{
	public void sendAge(int age) throws Exception
	{
		if (age > 20)
		{
			throw new AgeBarredException("eligible for marrage");
		}else if(age<20){
			
			System.out.println("age:" + age);
		}
		else{
			System.out.println("=======");
			
		}
	}

	public static void main(String[] args) throws Exception
	{
		UserDefinedException u = new UserDefinedException();
		u.sendAge(22);
	}
}

class AgeBarredException extends Exception
{
	public AgeBarredException(String strr)
	{
		super(strr);
	}
}