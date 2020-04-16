package com.multithreas;

class Syn1
{
	public void message1(String str)
	{
		synchronized (this)
		{
			System.out.println("msg"+str+Thread.currentThread().getName());
		}
	}
}
class Th11 extends Thread
{
	Syn1 s;
public void run()
{
	s.message1("giri");
}	
}
class Th22 extends Thread
{
	Syn1 s;
	public void run()
	{
		s.message1("from");
	}	
}
class Th33 extends Thread
{
	Syn1 s;
	public void run()
	{
		s.message1("chennai");
	}	
}
public class SynchronizedBlock
{
public static void main(String[] args)
{
	
	Th11 t=new Th11();
	t.start();
	Th22 t2=new Th22();
	t2.start();
	Th33 t3=new Th33();
	t3.start();
}
}
