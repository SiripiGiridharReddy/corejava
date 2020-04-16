package com.multhread;
class User6 extends Thread
{
	public void start()//not executed thread class Start method
	{
		for (int i = 0; i < 4; i++)
		{
			System.out.println(i);
		}
	}
}
public class Mul6
{
public static void main(String[] args)
{
	User6 n=new User6();
	n.start();
}
}
