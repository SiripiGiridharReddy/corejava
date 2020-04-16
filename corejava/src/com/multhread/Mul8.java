package com.multhread;
class User8 extends Thread
{
	@Override
	public void run()
	{
		for (int i = 0; i < 4; i++)
		{
			System.out.println("userThread:" + i);
		}

	}

}
class User88 extends Thread
{

	@Override
	public void run()
	{
		for (int i = 0; i < 4; i++)
		{
			System.out.println("userThread88:"+i);
		}
		
	}
	
}

public class Mul8
{
public static void main(String[] args)
{
	User8 nn=new User8();
	nn.start();
	User88 nnn=new User88();
	nnn.start();
}
}
