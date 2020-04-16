package com.multhread;
class User9 implements Runnable
{
 @Override
 	public void run()
 	{
	 System.out.println("user runnabke");
 		
 	}	
}


public class Mul9
{
public static void main(String[] args)
{
	User9 n=new User9();
	Thread t=new Thread(n);
	t.start();
	System.out.println("main");
	
}


}
