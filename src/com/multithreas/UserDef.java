package com.multithreas;
class Mul extends Thread
{
	@Override
	public void run() 
	{
		for (int i = 0; i < 12; i++)
		{
			try
			{
				System.out.println("userThread:" + i);
				Thread.sleep(1000);
			} catch (InterruptedException e)
			{
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}

	}
}
class Mul1 extends Thread
{
	@Override
	public void run() 
	{
		for (int i = 0; i < 12; i++)
		{
			System.out.println("userThread1:" + i);
			Thread.yield();
		}
		
	}
}

public class UserDef
{
	public static void main(String[] args)
	{
		Mul nn = new Mul();
		Mul1 nn1 = new Mul1();
		nn1.start();
		nn.start();
		
	}

}
