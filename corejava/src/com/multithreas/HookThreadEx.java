package com.multithreas;
class User4 extends Thread
{

	public void run()
	{
		System.out.println("Hook thread");
	}
}

public class HookThreadEx
{
	public static void main(String[] args) throws Exception
	{
		User4 u=new User4();
		Runtime r=Runtime.getRuntime();
		r.addShutdownHook(u);
		int  i;
		for (i = 1; i < 10; i++)
		{
			Thread.sleep(1000);
			System.out.println("giri");
			if(i==6)
			{
				System.exit(0);
			}
		
		}
		
		

	}
}
