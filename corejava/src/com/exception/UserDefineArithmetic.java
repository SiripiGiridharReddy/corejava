package com.exception;
import java.util.Scanner;


public class UserDefineArithmetic
{
	
	public void age(int age)
	{
		if(age>20)
		throw new ArithmeticException("eligible for marrage");
		else
			throw new ArithmeticException("not eligible for marrage");
	}
	
	public static void main(String[] args)
	{
		Scanner s=new Scanner(System.in);
		System.out.println("enter age");
		int age=s.nextInt();
		UserDefineArithmetic a=new  UserDefineArithmetic();
		a.age(age);
		
		
	}
	
}
