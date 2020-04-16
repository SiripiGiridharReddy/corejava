package com.multithreas;
class DemonEx extends Thread
{
	public void run()

	{
		for (int i = 0; i < 20; i++)
		{
			try
			{
				Thread.sleep(700);
				System.out.println("suppdrt--emon thread");
			} catch (InterruptedException e)
			{
				e.printStackTrace();
			}
		}
	}
}
public class DemonThread
{
	public static void main(String[] args) throws Exception
	{
		DemonEx e = new DemonEx();
		e.setDaemon(true);
		e.start();

		for (int i = 1; i < 7; i++)
		{
			Thread.sleep(800);
			System.out.println(i);
		}

	}
}
class Demonm extends DemonEx implements Runnable
{
	

}