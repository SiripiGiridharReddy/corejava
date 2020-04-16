package com.multithreas;
class UserTh extends Thread
{
	public void run()
	{
		System.out.println("0--args");
		run(10);
	}
	public void run(int a)
	{
		System.out.println("1--args");
	}
}

public class UserThreas
{
	public static void main(String[] args)
	{
		
		UserTh t=new UserTh();
		t.start();
		
		
		for (int i = 0; i < 7; i++)
		{
			System.out.println("main");
		}
		
		
 	}
}
