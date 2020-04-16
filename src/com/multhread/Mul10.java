package com.multhread;

public class Mul10
{
public static void main(String[] args)
{
	Thread t=new Thread()
	{
		@Override
		public void run()
		{
			System.out.println("first run");
		}
		
	};
	t.start();
Thread tq=new Thread()
{
	public void run() 
	{
	System.out.println("second run");	
	}
	};
	tq.start();
}
}