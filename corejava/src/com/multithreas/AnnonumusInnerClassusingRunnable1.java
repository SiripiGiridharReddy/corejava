package com.multithreas;

public class AnnonumusInnerClassusingRunnable1
{
	public static void main(String[] args)
	{
		Runnable r=new Runnable()
		
		{
			public void run()
			{
				for (int i = 0; i < 5; i++)
				{
					System.out.println("first running");
				}
			}
		};
		Thread t=new Thread(r);
		t.start();
		Runnable r1=new Runnable()
		
		{
			public void run()
			{
				for (int i = 0; i < 5; i++)
				{
					System.out.println("second running");
				}
			}
		};
		Thread t1=new Thread(r1);
		t1.start();
		
	}
}
