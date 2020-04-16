package com.multhread;
class User1 extends Thread
{
	public void run()
	{
		System.out.println("0--args ment");
		run(10);
	}

	public void run(int a)
	{
		System.out.println("one aregment");
	}
}

public class Mul4
{
	public static void main(String[] args)
	{
	User1 i=new User1();
	i.start();
		for (int j = 0; j < 3; j++)
		{
			System.out.println("main");
		}
	}
}
