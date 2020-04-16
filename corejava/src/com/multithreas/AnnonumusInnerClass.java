package com.multithreas;
public class AnnonumusInnerClass
{
	public static void main(String[] args)
	{
		Thread t = new Thread()
		{
			public void run()
			{
				System.out.println("thread 1");
				System.out.println(Thread.currentThread());
			}
			
		};
		System.out.println(Thread.currentThread());
		Thread t1=new Thread()
		{
			public void run()
			{
				
				System.out.println(Thread.currentThread());
				System.out.println("thread 2");
			}
		};
t.start();
t1.start();

	}
}
