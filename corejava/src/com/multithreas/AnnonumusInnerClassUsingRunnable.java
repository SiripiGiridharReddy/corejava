package com.multithreas;

public class AnnonumusInnerClassUsingRunnable
{

	public static void main(String[] args)
	{
		Runnable r=new Runnable()
		{
			public void run()
			{
				System.out.println("user 1");
			}
		};
		Runnable r1=new Runnable()
		{
			
			public void run()
			{
				System.out.println("user 2");
				
			}
		};
		
		Thread t=new Thread(r);
		t.start();
		Thread t1=new Thread(r1);
		t1.start();
	}
}
