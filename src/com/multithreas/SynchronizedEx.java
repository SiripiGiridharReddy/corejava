package com.multithreas;
class Regstration
{
	synchronized static void check(String str)
	{
		for (int i = 0; i < 3; i++)
		{
			System.out.println(Thread.currentThread().getName() + ":" + str);

		}
	}
}

class Thread1 extends Thread
{
	public void run()
	{
		Regstration.check("giri");
	}
}

class Thread2 extends Thread
{
	public void run()
	{
		Regstration.check("arun");
	}
}

class Thread3 extends Thread
{
	public void run()
	{
		Regstration.check("chennai");
	}
}

public class SynchronizedEx
{
	public static void main(String[] args)
	{
		new Thread1().start();
		new Thread2().start();
		new Thread3().start();

	}
}
