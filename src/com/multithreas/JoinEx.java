package com.multithreas;
class Exx extends Thread
{
	public void run()
	{
		for (int i = 0; i < 5; i++)
		{
			try
			{
				Thread.sleep(800);
				System.out.println(Thread.currentThread().getName()+":"+i);
			} catch (InterruptedException e)
			{
				e.printStackTrace();
			}
		}
	}
}
public class JoinEx
{
	public static void main(String[] args)throws Exception
	{
		Exx e=new Exx();
		e.start();
		Exx e1=new Exx();
		e1.start();
		e.join();
		
		for (int i = 0; i < 5; i++)
		{
			Thread.sleep(600);
			System.out.println(Thread.currentThread().getName()+":"+i);
		}
		

	}
}