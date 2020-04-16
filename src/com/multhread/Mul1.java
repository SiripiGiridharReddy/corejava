package com.multhread;
class MyThread extends Thread
{
	@Override
	public void run()
	{
		for(int i=1;i<10;i++)
		{
			System.out.println(i);
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}
public class Mul1
{
	public static void main(String[] args)
	{
		MyThread t=new MyThread();
		t.start();
		System.out.println(Thread.currentThread());
		for (int i = 0; i < 3; i++)
		{
			System.out.println("main");
		}
	}
}
