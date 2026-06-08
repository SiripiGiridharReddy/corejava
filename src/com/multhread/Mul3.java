package com.multhread;
class User extends Thread
{
	public void run()
	{
		System.out.println("user run");
		System.out.println("Current thread=run="+Thread.currentThread());

	}
}

public class Mul3
{
	public static void main(String[] args)
	{
		User u = new User();
		System.out.println("Current thread=="+Thread.currentThread());

		u.run();
	}

}
