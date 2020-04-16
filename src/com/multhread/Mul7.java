package com.multhread;
class User7 extends Thread
{
	@Override
	public void run()
	{
		for (int i = 0; i < 4; i++)
		{
			System.out.println("userThread:"+i);
		}
		
	}
}

public class Mul7
{
	public static void main(String[] args)
	{
		User7 n = new User7();
		User7 n1= new User7();
		User7 n2= new User7();
		n.start();
		n1.start();
		n2.start();
	}
}
