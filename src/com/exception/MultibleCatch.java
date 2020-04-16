package com.exception;
import java.util.Scanner;

public class MultibleCatch
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner(System.in);
		System.out.println("enter a number");
		int x = s.nextInt();
		try
		{

			System.out.println(10 / x);
			System.out.println("giri".charAt(20));
		}
		catch (ArithmeticException | ArrayIndexOutOfBoundsException ad)
		{
			System.out.println(ad);
		} catch (StringIndexOutOfBoundsException st)
		{
			System.out.println("this is long string");
		}
		catch(Exception e)
		
		{
			e.printStackTrace();
		}
		
		System.out.println("rest of the application");
	}
}
