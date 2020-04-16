package com.multithreas;
class Ex extends Thread
{

	public void run()
	{
		for (int i = 0; i < 1; i++)
		{
			System.out.println("user1");
		}
	}

}

class Ex2 extends Thread
{
	public void run()
	{
		System.out.println("user2");
		System.out.println("name of the thread:"
				+ Thread.currentThread().getName());
		Thread.currentThread().setName("welcome");
		System.out.println("afterthreadName:"
				+ Thread.currentThread().getName());
	}
}

public class User1

{
	public static void main(String[] args)
	{
		Ex2 e1 = new Ex2();
		e1.start();
		Ex2 e = new Ex2();
		e.start();
		System.out.println("first thread Id:"+e1.getId());
System.out.println("second thread Id:"+e.getId());
		System.out.println(Thread.currentThread().getPriority());
		Thread t = Thread.currentThread();
		System.out.println(t);
		System.out.println(t.getName());
		System.out.println("main threadId::"+Thread.currentThread().getId());
		System.out.println("activeCount:"+t.activeCount());
	}
}
