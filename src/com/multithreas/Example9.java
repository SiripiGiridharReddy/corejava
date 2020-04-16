package com.multithreas;
class Ex22 extends Thread
{
	public void run()
	{
		System.out.println(Thread.currentThread().getName());
	System.out.println(Thread.currentThread().getPriority());	
		
	}
}
public class Example9
{
	public static void main(String[] args)
	{
		Ex22 ex22=new Ex22();
		ex22.start();
		ex22.setPriority(5);
		Ex22 ex222=new Ex22();
		ex222.start();
		ex222.setPriority(8);
	}
}
