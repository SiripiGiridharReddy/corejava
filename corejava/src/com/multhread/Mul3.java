package com.multhread;
class User extends Thread
{
	public void run()
	{
		System.out.println("user run");
	}
}

public class Mul3
{
	public static void main(String[] args)
	{
		User u = new User();
		u.run();
	}

}
