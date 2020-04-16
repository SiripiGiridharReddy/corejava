package com.multithreas;

public class Interupt
{
	public static void main(String[] args)throws Exception
	{
		Thread t=new Thread()
		{
			public void run()
			{
				try
				{
					for (int i = 0; i < 4; i++)
					{
						Thread.sleep(900);
						System.out.println("interrupted exception");
					}
				} catch (InterruptedException e)
				{
					e.printStackTrace();
				}
			}
		};
		t.start();
		t.yield();
		for (int i = 0; i < 6; i++)
			
		{
		Thread.sleep(600);
			System.out.println("main:"+i);
		}
		
	}
}
